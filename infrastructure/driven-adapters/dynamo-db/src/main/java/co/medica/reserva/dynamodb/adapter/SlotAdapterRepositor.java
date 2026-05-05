package co.medica.reserva.dynamodb.adapter;

import co.medica.reserva.dynamodb.entity.ReservaEntity;
import co.medica.reserva.dynamodb.entity.SlotEntity;
import co.medica.reserva.dynamodb.helper.TemplateAdapterOperations;
import co.medica.reserva.dynamodb.utils.ReservaEntityType;
import co.medica.reserva.dynamodb.utils.ReservaKeys;
import co.medica.reserva.dynamodb.utils.ReservaStatusType;
import co.medica.reserva.model.reservation.Reservation;
import co.medica.reserva.model.slotmodel.SlotModel;
import co.medica.reserva.model.slotmodel.gateways.CreateSchedule;
import org.reactivecommons.utils.ObjectMapper;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedAsyncClient;
import software.amazon.awssdk.enhanced.dynamodb.Expression;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class SlotAdapterRepositor extends TemplateAdapterOperations<SlotModel, String, SlotEntity> {
    protected SlotAdapterRepositor(DynamoDbEnhancedAsyncClient dynamoDbEnhancedAsyncClient, ObjectMapper mapper, Function<SlotEntity, SlotModel> toEntityFn, String tableName, String... index) {
        super(dynamoDbEnhancedAsyncClient, mapper, toEntityFn, tableName, index);
    }

    public Mono<SlotModel> createSlot(SlotModel slotModel) {
        String date = slotModel.getDate(); // esperado: yyyy-MM-dd
        String time = slotModel.getStartTime();
        String doctorId = slotModel.getDoctorId();
        String specialty = slotModel.getSpecialty();
        String branch = slotModel.getBranchId();

        SlotModel slot = SlotModel.builder()
                .pk(ReservaKeys.medicoPk(doctorId) + "#DATE#" + date)
                .sk("SLOT#" + time)

                .bySpecialtyDatePk("SPECIALTY#" + specialty + "#DATE#" + date)
                .bySpecialtyDateSk("DOCTOR#" + doctorId + "#TIME#" + time)

                .byBranchSpecialtyDatePk("BRANCH#" + branch + "#SPECIALTY#" + specialty + "#DATE#" + date)
                .byBranchSpecialtyDateSk("DOCTOR#" + doctorId + "#TIME#" + time)

                .doctorId(doctorId)
                .doctorName(slotModel.getDoctorName())
                .specialty(specialty)
                .branchId(branch)

                .date(date)
                .startTime(time)
                .endTime(slotModel.getEndTime())

                .status("AVAILABLE")
                .createdAt(LocalDateTime.now().toString())
                .build();

        return save(slot);
    }


    public Mono<SlotModel> reserveSlot(String doctorId, String date, String startTime, String reservationId) {
        String pk = ReservaKeys.medicoPk(doctorId) + "#DATE#" + date;
        String sk = "SLOT#" + startTime;

        SlotModel slotToReserve  = SlotModel.builder()
                .pk(pk)
                .sk(sk)
                .status("RESERVED")
                .reservationId(reservationId)
                .updatedAt(LocalDateTime.now().toString())
                .build();

        Expression codition = Expression.builder()
                .expression("#status = :available")
                .putExpressionName("#status", "status")
                .putExpressionValue(":available", AttributeValue.builder().s("AVAILABLE").build())
                .build();

        return updateItem(slotToReserve, codition);
    }

    public Mono<List<SlotModel>> createSlotsForDoctor(CreateSchedule cmd) {
        List<SlotModel> slots = buildSlots(cmd);

        return Flux.fromIterable(slots)
                .flatMap(this::createSlot)
                .collectList();
    }

    private List<SlotModel> buildSlots(CreateSchedule cmd) {
        LocalTime current = LocalTime.parse(cmd.getStartTime());
        LocalTime end = LocalTime.parse(cmd.getEndTime());
        int duration = cmd.getSlotDurationMinutes();

        List<SlotModel> slots = new ArrayList<>();

        while (!current.plusMinutes(duration).isAfter(end)) {
            LocalTime slotEnd = current.plusMinutes(duration);

            slots.add(SlotModel.builder()
                    .doctorId(cmd.getDoctorId())
                    .doctorName(cmd.getDoctorName())
                    .specialty(cmd.getSpecialty())
                    .branchId(cmd.getBranchId())
                    .date(cmd.getDate())
                    .startTime(current.toString())
                    .endTime(slotEnd.toString())
                    .status("AVAILABLE")
                    .build());

            current = slotEnd;
        }

        return slots;
    }

    public Mono<SlotModel> getSlot(String doctorId, String date, String startime) {
        String pk = ReservaKeys.medicoPk(doctorId) + "#DATE#" + date;
        String sk = "SLOT#" + startime;

        return getBykey()
    }
}

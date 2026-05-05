package co.medica.reserva.dynamodb.adapter;

import co.medica.reserva.dynamodb.entity.ReservaEntity;
import co.medica.reserva.dynamodb.helper.TemplateAdapterOperations;
import co.medica.reserva.dynamodb.utils.ReservaEntityType;
import co.medica.reserva.dynamodb.utils.ReservaKeys;
import co.medica.reserva.dynamodb.utils.ReservaStatusType;
import co.medica.reserva.model.reservation.CreateReservation;
import co.medica.reserva.model.reservation.Reservation;
import org.reactivecommons.utils.ObjectMapper;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedAsyncClient;

import java.time.LocalDateTime;
import java.util.UUID;

public class ReservaAdapterRepository  extends TemplateAdapterOperations<Reservation, String, ReservaEntity>
{

    public ReservaAdapterRepository(DynamoDbEnhancedAsyncClient connectionFactory, ObjectMapper mapper) {
        /**
         *  Could be use mapper.mapBuilder if your domain model implement builder pattern
         *  super(repository, mapper, d -> mapper.mapBuilder(d,ObjectModel.ObjectModelBuilder.class).build());
         *  Or using mapper.map with the class of the object model
         */
        super(connectionFactory, mapper, d -> mapper.map(d, Reservation.class /*domain model*/), "table_name", "secondary_index" /*index is optional*/);
    }

    public Mono<Reservation> createRecerva(CreateReservation createReservation) {
        String reservaId = UUID.randomUUID().toString();
        String reservaPk = ReservaKeys.reservaPk(reservaId);

        Reservation metadata = Reservation.builder()
                .pk(reservaPk)
                .sk(ReservaKeys.metadataSk())
                .type(ReservaEntityType.METADATA.name())
                .status(ReservaStatusType.RESERVED.name())
                .creationDate(LocalDateTime.now().toString())
                .notes(createReservation.getNotes())
                .version(ReservaKeys.versionSk())
                .build();

        Reservation paciente = Reservation.builder()
                .pk(reservaPk)
                .sk(ReservaKeys.pacienteSk())
                .type("PACIENTE")
                .patientId(createReservation.getPatientId())
                .patientName(createReservation.getPatientName())
                .patientEmail(createReservation.getPatientEmail())
                .build();

        Reservation medico = Reservation.builder()
                .pk(reservaPk)
                .sk(ReservaKeys.medicoSk())
                .type(ReservaEntityType.MEDICO.name())
                .doctorId(createReservation.getDoctorId())
                .doctorName(createReservation.getDoctorName())
                .doctorEmail(createReservation.getDoctorEmail())
                .specialty(createReservation.getSpecialty())
                .location(createReservation.getLocation())
                .build();

        return save(metadata)
                .then(save(paciente))
                .then(save(medico));
    }


}
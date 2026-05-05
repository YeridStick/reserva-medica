package co.medica.reserva.model.slotmodel.gateways;

import lombok.*;

@Getter
@Setter
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class CreateSchedule {
    private String doctorId;
    private String doctorName;
    private String specialty;
    private String branchId;

    private String date;       // yyyy-MM-dd
    private String startTime;  // HH:mm
    private String endTime;    // HH:mm

    private Integer slotDurationMinutes; // ejemplo: 30
}

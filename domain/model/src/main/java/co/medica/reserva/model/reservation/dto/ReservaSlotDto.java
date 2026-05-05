package co.medica.reserva.model.reservation.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
//@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class ReservaSlotDto {
    private String doctorId;
    private String specialty;
    private String location;
    private String appointmentDate;          // Motivo de consulta o notas médicas
    private String startTime;
    private String endTime;
}

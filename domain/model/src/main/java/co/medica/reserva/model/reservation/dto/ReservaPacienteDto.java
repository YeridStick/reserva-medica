package co.medica.reserva.model.reservation.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Setter;

@Setter
//@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class ReservaPacienteDto {
    private String patientId;
    private String patientName;
    private String patientEmail;
}

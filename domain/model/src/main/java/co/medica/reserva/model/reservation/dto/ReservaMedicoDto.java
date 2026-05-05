package co.medica.reserva.model.reservation.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Setter;

@Setter
//@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class ReservaMedicoDto {
    private String doctorId;
    private String doctorName;
    private String doctorEmail;
    private String specialty; // GSI PK
    private String location;  // Sede (Neiva Centro, etc)
}

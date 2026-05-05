package co.medica.reserva.model.reservation.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Setter;

@Setter
//@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class ReservaMetadataDto {
    private String status;
    private String creationDate;
    private String notes;
}

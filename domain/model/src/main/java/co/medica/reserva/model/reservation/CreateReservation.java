package co.medica.reserva.model.reservation;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
//@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class CreateReservation {
    // --- SECCIÓN: METADATA / INFO GENERAL ---
    private String description;
    private String creationDate; // Recomendado String ISO-8601 para DynamoDB
    private String status;       // DISPONIBLE, OCUPADO, CANCELADA, COMPLETADA
    private String notes;

    // --- SECCIÓN: PACIENTE ---
    private String patientId;
    private String patientName;
    private String patientEmail;

    // --- SECCIÓN: MÉDICO ---
    private String doctorId;
    private String doctorName;
    private String doctorEmail;
    private String specialty;
    private String location;  // Sede (Neiva Centro, etc)

    // --- SECCIÓN: CITA / SLOT ---
    private String appointmentDate; // Fecha y hora específica
    private String startTime;
    private String endTime;
}

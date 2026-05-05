package co.medica.reserva.model.reservation;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Reservation {
    private String pk;
    private String sk;
    private String type;

    // --- SECCIÓN: METADATA / INFO GENERAL ---
    private String status;
    private String creationDate;
    private String notes;

    // Control de concurrencia (FUNDAMENTAL para HU-001)
    private Long version;

    // --- SECCIÓN: PACIENTE ---
    private String patientId;
    private String patientName;
    private String patientEmail;

    // --- SECCIÓN: MÉDICO & SEDE ---
    private String doctorId;
    private String doctorName;
    private String doctorEmail;
    private String specialty; // GSI PK
    private String location;  // Sede (Neiva Centro, etc)

    // --- SECCIÓN: CITA / SLOT ---
    private String appointmentDate;          // Motivo de consulta o notas médicas
    private String startTime;
    private String endTime;
}

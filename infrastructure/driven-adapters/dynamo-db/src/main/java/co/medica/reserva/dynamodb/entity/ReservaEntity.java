package co.medica.reserva.dynamodb.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@DynamoDbBean
public class ReservaEntity {

    private String pk; // MEDICO#ID, PACIENTE#ID
    private String sk; // METADATA, SLOT#FECHA, RESERVA#FECHA

    // Campo de control para saber qué tipo de registro es
    private String type; // MEDICO, SLOT, RESERVA, PACIENTE

    // --- SECCIÓN: METADATA / INFO GENERAL ---
    private String description;
    private String creationDate; // Recomendado String ISO-8601 para DynamoDB
    private String status;       // DISPONIBLE, OCUPADO, CANCELADA, COMPLETADA

    // --- SECCIÓN: PACIENTE ---
    private String patientId;
    private String patientName;
    private String patientEmail;

    // --- SECCIÓN: MÉDICO ---
    private String doctorId;
    private String doctorName;
    private String doctorEmail;
    private String specialty;

    // --- SECCIÓN: CITA / SLOT ---
    private String appointmentDate; // Fecha y hora específica
    private String notes;            // Motivo de consulta o notas médicas

    @DynamoDbPartitionKey
    @DynamoDbAttribute("PK")
    public String getPk() {
        return pk;
    }

    @DynamoDbSortKey
    @DynamoDbAttribute("SK")
    public String getSk() {
        return sk;
    }

    @DynamoDbAttribute("Type")
    public String getType() {
        return type;
    }
}
package co.medica.reserva.dynamodb.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import software.amazon.awssdk.enhanced.dynamodb.extensions.annotations.DynamoDbVersionAttribute;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@DynamoDbBean
public class ReservaEntity {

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
    private String appointmentDate;
    private String startTime;
    private String endTime;

    @DynamoDbPartitionKey
    @DynamoDbAttribute("PK")
    public String getPk() { return pk; }

    @DynamoDbSortKey
    @DynamoDbAttribute("SK")
    public String getSk() { return sk; }

    @DynamoDbAttribute("Type")
    public String getType() { return type; }

    // Permite que Dynamo maneje la concurrencia automáticamente
    @DynamoDbVersionAttribute
    @DynamoDbAttribute("version")
    public Long getVersion() { return version; }

    // GSI para buscar médicos por especialidad
    @DynamoDbSecondaryPartitionKey(indexNames = "Specialty-Index")
    @DynamoDbAttribute("specialty")
    public String getSpecialty() { return specialty; }

    // GSI para buscar por Sede
    @DynamoDbSecondaryPartitionKey(indexNames = "Location-Index")
    @DynamoDbAttribute("location")
    public String getLocation() { return location; }
}
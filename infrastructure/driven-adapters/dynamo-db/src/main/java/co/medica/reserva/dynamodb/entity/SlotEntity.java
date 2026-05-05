package co.medica.reserva.dynamodb.entity;

import lombok.*;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@DynamoDbBean
public class SlotEntity {

    // 🔹 PRIMARY KEY
    private String pk;
    private String sk;

    // 🔹 GSI 1 (por especialidad + fecha)
    private String bySpecialtyDatePk;
    private String bySpecialtyDateSk;

    // 🔹 GSI 2 (por sede + especialidad + fecha)
    private String byBranchSpecialtyDatePk;

    private String byBranchSpecialtyDateSk;

    // 🔹 Datos del dominio
    private String doctorId;
    private String doctorName;

    private String specialty;
    private String branchId;

    private String date;
    private String startTime;
    private String endTime;

    private String status; // AVAILABLE | RESERVED

    private String reservationId; // cuando se reserve

    private String createdAt;

    @DynamoDbPartitionKey
    @DynamoDbAttribute("PK")
    public String getPk() { return pk; }

    @DynamoDbSortKey
    @DynamoDbAttribute("SK")
    public String getSk() { return sk; }

    @DynamoDbSecondaryPartitionKey(indexNames = "gsi_specialty_date")
    public String getBySpecialtyDatePk() { return bySpecialtyDatePk; }

    @DynamoDbSecondarySortKey(indexNames = "gsi_specialty_date")
    public String getBySpecialtyDateSk() { return bySpecialtyDateSk; }

    @DynamoDbSecondaryPartitionKey(indexNames = "gsi_branch_specialty_date")
    public String getByBranchSpecialtyDatePk() { return byBranchSpecialtyDatePk; }

    @DynamoDbSecondarySortKey(indexNames = "gsi_branch_specialty_date")
    public String getByBranchSpecialtyDateSk() { return byBranchSpecialtyDateSk; }
}
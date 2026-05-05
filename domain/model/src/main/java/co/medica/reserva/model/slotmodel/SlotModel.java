package co.medica.reserva.model.slotmodel;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
//import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
//@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class SlotModel {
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
    private String updatedAt;
}


package co.medica.reserva.dynamodb.utils;

import lombok.NoArgsConstructor;

import java.util.Date;

@NoArgsConstructor
public class ReservaKeys {
    private static final String RESERVA = "RESERVA";
    private static final String RESERVA_PREFIX = "RESERVA#";
    private static final String METADATA = "METADATA";
    private static final String METADATA_PREFIX = "METADATA#";
    private static final Long VERSION = 1L;
    private static final String PACIENTES = "PACIENTES";
    private static final String PACIENTES_PREFIX = "PACIENTES#";
    private static final String MEDICO = "MEDICO";
    private static final String MEDICO_PREFIX = "MEDICO#";
    private static final String SLOT  = "SLOT";
    private static final String SLOT_PREFIX = "SLOT#";
    private static final String DATEPREFIX  = "DATE";

    public static String reserva() {
        return RESERVA;
    }
    public static String metadataSk() {
        return METADATA;
    }
    public static Long versionSk() {
        return VERSION;
    }
    public static String pacienteSk() {
        return PACIENTES;
    }
    public static String medicoSk() {
        return MEDICO;
    }
    public static String slotSk() {
        return SLOT;
    }


    public static String datePerfix(String date) {
        return DATEPREFIX + date;
    }

    public static String metadataPrefix() {
        return METADATA_PREFIX;
    }
    public static String reservaPk(String reservaId) {
        return RESERVA_PREFIX + reservaId;
    }
    public static String metadataPk(String metadataId) {
        return METADATA_PREFIX + metadataId;
    }
    public static String reservaMetadataPk(String reservaId) {
        return RESERVA_PREFIX + reservaId;
    }
    public static String pacientePk(String pacienteId) {
        return PACIENTES_PREFIX + pacienteId;
    }
    public static String medicoPk(String medicoId) {
        return MEDICO_PREFIX + medicoId;
    }
    public static String SlotPk(String time) {
        return SLOT_PREFIX + time;
    }

    public static String doctorDatePk(String doctorId, String date) {
        return "MEDICO#" + doctorId + "#DATE#" + date;
    }

    public static String slotSk(String startTime) {
        return "SLOT#" + startTime;
    }

    public static String specialtyDatePk(String specialty, String date) {
        return "SPECIALTY#" + specialty + "#DATE#" + date;
    }

    public static String branchSpecialtyDatePk(String branch, String specialty, String date) {
        return "BRANCH#" + branch + "#SPECIALTY#" + specialty + "#DATE#" + date;
    }

    public static String doctorTimeSk(String doctorId, String time) {
        return "DOCTOR#" + doctorId + "#TIME#" + time;
    }
}

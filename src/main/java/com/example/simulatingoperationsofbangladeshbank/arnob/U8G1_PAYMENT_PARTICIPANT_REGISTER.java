package com.example.simulatingoperationsofbangladeshbank.arnob;

public class U8G1_PAYMENT_PARTICIPANT_REGISTER {
    private String instituteName, participantCode, participantType, status;

    public U8G1_PAYMENT_PARTICIPANT_REGISTER(String instituteName, String participantCode, String participantType, String status) {
        this.instituteName = instituteName;
        this.participantCode = participantCode;
        this.participantType = participantType;
        this.status = status;
    }

    public String getInstituteName() {
        return instituteName;
    }

    public void setInstituteName(String instituteName) {
        this.instituteName = instituteName;
    }

    public String getParticipantCode() {
        return participantCode;
    }

    public void setParticipantCode(String participantCode) {
        this.participantCode = participantCode;
    }

    public String getParticipantType() {
        return participantType;
    }

    public void setParticipantType(String participantType) {
        this.participantType = participantType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "U8G1_PAYMENT_PARTICIPANT_REGISTER{" +
                "instituteName='" + instituteName + '\'' +
                ", participantCode='" + participantCode + '\'' +
                ", participantType='" + participantType + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}

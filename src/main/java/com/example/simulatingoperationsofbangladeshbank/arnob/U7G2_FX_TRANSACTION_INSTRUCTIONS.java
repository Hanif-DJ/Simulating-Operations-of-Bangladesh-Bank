package com.example.simulatingoperationsofbangladeshbank.arnob;

import java.time.LocalDate;

public class U7G2_FX_TRANSACTION_INSTRUCTIONS {

    private String instructionID, transactionType, currencyCode;
    private float amount;
    private LocalDate instructionDate;

    public U7G2_FX_TRANSACTION_INSTRUCTIONS(String instructionID, String transactionType, String currencyCode, float amount, LocalDate instructionDate) {
        this.instructionID = instructionID;
        this.transactionType = transactionType;
        this.currencyCode = currencyCode;
        this.amount = amount;
        this.instructionDate = instructionDate;
    }

    public String getInstructionID() {
        return instructionID;
    }

    public void setInstructionID(String instructionID) {
        this.instructionID = instructionID;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public float getAmount() {
        return amount;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    public LocalDate getInstructionDate() {
        return instructionDate;
    }

    public void setInstructionDate(LocalDate instructionDate) {
        this.instructionDate = instructionDate;
    }

    @Override
    public String toString() {
        return "U7G2_FX_TRANSACTION_INSTRUCTIONS{" +
                "instructionID='" + instructionID + '\'' +
                ", transactionType='" + transactionType + '\'' +
                ", currencyCode='" + currencyCode + '\'' +
                ", amount=" + amount +
                ", instructionDate=" + instructionDate +
                '}';
    }
}

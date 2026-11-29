package com.example.simulatingoperationsofbangladeshbank.arnob;

import java.time.LocalDate;

public class U7G6_RESERVE_MOVEMENT_MONITOR {

    private String transactionID, currencyCode, movementType;
    private float amount, balance;
    private LocalDate date;

    public U7G6_RESERVE_MOVEMENT_MONITOR(String transactionID, String currencyCode, String movementType, float amount, float balance, LocalDate date) {
        this.transactionID = transactionID;
        this.currencyCode = currencyCode;
        this.movementType = movementType;
        this.amount = amount;
        this.balance = balance;
        this.date = date;
    }

    public String getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(String transactionID) {
        this.transactionID = transactionID;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public String getMovementType() {
        return movementType;
    }

    public void setMovementType(String movementType) {
        this.movementType = movementType;
    }

    public float getAmount() {
        return amount;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "U7G6_RESERVE_MOVEMENT_MONITOR{" +
                "transactionID='" + transactionID + '\'' +
                ", currencyCode='" + currencyCode + '\'' +
                ", movementType='" + movementType + '\'' +
                ", amount=" + amount +
                ", balance=" + balance +
                ", date=" + date +
                '}';
    }
}

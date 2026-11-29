package com.example.simulatingoperationsofbangladeshbank.arnob;

import java.time.LocalDate;

public class U7G3_FOREIGN_RESERVE_LEDGER {
    private String currencyCode;
    private float reserveBalance;
    private LocalDate asOfDate;

    public U7G3_FOREIGN_RESERVE_LEDGER(String currencyCode, float reserveBalance, LocalDate asOfDate) {
        this.currencyCode = currencyCode;
        this.reserveBalance = reserveBalance;
        this.asOfDate = asOfDate;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public float getReserveBalance() {
        return reserveBalance;
    }

    public void setReserveBalance(float reserveBalance) {
        this.reserveBalance = reserveBalance;
    }

    public LocalDate getAsOfDate() {
        return asOfDate;
    }

    public void setAsOfDate(LocalDate asOfDate) {
        this.asOfDate = asOfDate;
    }

    @Override
    public String toString() {
        return "U7G3_FOREIGN_RESERVE_LEDGER{" +
                "currencyCode='" + currencyCode + '\'' +
                ", reserveBalance=" + reserveBalance +
                ", asOfDate=" + asOfDate +
                '}';
    }
}

package com.example.simulatingoperationsofbangladeshbank.arnob;

import java.time.LocalDate;

public class U8G5_SETTLEMENT_CONFIRMATIONS {

    private float totalAmount;
    private LocalDate settlementDate;

    public U8G5_SETTLEMENT_CONFIRMATIONS(float totalAmount, LocalDate settlementDate) {
        this.totalAmount = totalAmount;
        this.settlementDate = settlementDate;
    }

    public float getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(float totalAmount) {
        this.totalAmount = totalAmount;
    }

    public LocalDate getSettlementDate() {
        return settlementDate;
    }

    public void setSettlementDate(LocalDate settlementDate) {
        this.settlementDate = settlementDate;
    }

    @Override
    public String toString() {
        return "U8G5_SETTLEMENT_CONFIRMATIONS{" +
                "totalAmount=" + totalAmount +
                ", settlementDate=" + settlementDate +
                '}';
    }
}

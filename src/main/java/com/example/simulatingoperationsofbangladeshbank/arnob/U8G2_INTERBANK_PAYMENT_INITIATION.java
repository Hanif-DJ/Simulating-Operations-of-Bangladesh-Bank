package com.example.simulatingoperationsofbangladeshbank.arnob;

import java.time.LocalDate;

public class U8G2_INTERBANK_PAYMENT_INITIATION {

    private String paymentType;
    private float amount;
    private LocalDate valueDate;

    public U8G2_INTERBANK_PAYMENT_INITIATION(String paymentType, float amount, LocalDate valueDate) {
        this.paymentType = paymentType;
        this.amount = amount;
        this.valueDate = valueDate;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public float getAmount() {
        return amount;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    public LocalDate getValueDate() {
        return valueDate;
    }

    public void setValueDate(LocalDate valueDate) {
        this.valueDate = valueDate;
    }

    @Override
    public String toString() {
        return "U8G2_INTERBANK_PAYMENT_INITIATION{" +
                "paymentType='" + paymentType + '\'' +
                ", amount=" + amount +
                ", valueDate=" + valueDate +
                '}';
    }
}

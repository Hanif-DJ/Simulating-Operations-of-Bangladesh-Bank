package com.example.simulatingoperationsofbangladeshbank.arnob;

public class U8G3_PAYMENTS_AWAITING_VERIFICATION {

    private String paymentID, validation;

    public U8G3_PAYMENTS_AWAITING_VERIFICATION(String paymentID, String validation) {
        this.paymentID = paymentID;
        this.validation = validation;
    }

    public String getPaymentID() {
        return paymentID;
    }

    public void setPaymentID(String paymentID) {
        this.paymentID = paymentID;
    }

    public String getValidation() {
        return validation;
    }

    public void setValidation(String validation) {
        this.validation = validation;
    }

    @Override
    public String toString() {
        return "U8G3_PAYMENTS_AWAITING_VERIFICATION{" +
                "paymentID='" + paymentID + '\'' +
                ", validation='" + validation + '\'' +
                '}';
    }
}

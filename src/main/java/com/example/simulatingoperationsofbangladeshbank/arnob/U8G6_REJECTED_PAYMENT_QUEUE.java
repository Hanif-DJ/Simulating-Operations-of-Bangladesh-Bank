package com.example.simulatingoperationsofbangladeshbank.arnob;

public class U8G6_REJECTED_PAYMENT_QUEUE {

    private String paymentID, rejectionReason;

    public U8G6_REJECTED_PAYMENT_QUEUE(String paymentID, String rejectionReason) {
        this.paymentID = paymentID;
        this.rejectionReason = rejectionReason;
    }

    public String getPaymentID() {
        return paymentID;
    }

    public void setPaymentID(String paymentID) {
        this.paymentID = paymentID;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    public void setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }

    @Override
    public String toString() {
        return "U8G6_REJECTED_PAYMENT_QUEUE{" +
                "paymentID='" + paymentID + '\'' +
                ", rejectionReason='" + rejectionReason + '\'' +
                '}';
    }
}

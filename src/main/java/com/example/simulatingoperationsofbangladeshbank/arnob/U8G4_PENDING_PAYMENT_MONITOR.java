package com.example.simulatingoperationsofbangladeshbank.arnob;

import java.time.LocalDate;

public class U8G4_PENDING_PAYMENT_MONITOR {

    private LocalDate fromDate, toDate;

    public U8G4_PENDING_PAYMENT_MONITOR(LocalDate fromDate, LocalDate toDate) {
        this.fromDate = fromDate;
        this.toDate = toDate;
    }

    public LocalDate getFromDate() {
        return fromDate;
    }

    public void setFromDate(LocalDate fromDate) {
        this.fromDate = fromDate;
    }

    public LocalDate getToDate() {
        return toDate;
    }

    public void setToDate(LocalDate toDate) {
        this.toDate = toDate;
    }

    @Override
    public String toString() {
        return "U8G4_PENDING_PAYMENT_MONITOR{" +
                "fromDate=" + fromDate +
                ", toDate=" + toDate +
                '}';
    }
}

package com.example.simulatingoperationsofbangladeshbank.arnob;

import java.time.LocalDate;

public class U8G7_SETTLEMENT_MONITOR {

    private LocalDate validFrom, validTo;

    public U8G7_SETTLEMENT_MONITOR(LocalDate validFrom, LocalDate validTo) {
        this.validFrom = validFrom;
        this.validTo = validTo;
    }

    public LocalDate getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(LocalDate validFrom) {
        this.validFrom = validFrom;
    }

    public LocalDate getValidTo() {
        return validTo;
    }

    public void setValidTo(LocalDate validTo) {
        this.validTo = validTo;
    }

    @Override
    public String toString() {
        return "U8G7_SETTLEMENT_MONITOR{" +
                "validFrom=" + validFrom +
                ", validTo=" + validTo +
                '}';
    }
}

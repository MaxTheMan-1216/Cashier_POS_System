package com.example.kassasystem;


import java.time.LocalDate;

public class SalesRecord {
    private final String prductId;
    private final int quantity;
    private final LocalDate date;

    public SalesRecord(String prductId, int quantity, LocalDate date) {
        this.prductId = prductId;
        this.quantity = quantity;
        this.date = date;
    }
    public String getPrductId() {
        return prductId;
    }
    public int getQuantity() {
        return quantity;
    }
    public LocalDate getDate() {
        return date;
    }
}

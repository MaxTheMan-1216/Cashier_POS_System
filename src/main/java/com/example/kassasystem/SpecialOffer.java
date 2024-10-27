package com.example.kassasystem;

import java.time.LocalDate;

public class SpecialOffer {
    private String prductId;
    private double offerPrice;
    private LocalDate startDate;
    private LocalDate endDate;
    private boolean forRegularCustomers;
    private boolean forBonusCustomers;

    public SpecialOffer(String productId, double offerPrice, LocalDate startDate, LocalDate endDate, boolean forRegularCustomers, boolean forBonusCustomers) {
        this.prductId = productId;
        this.offerPrice = offerPrice;
        this.startDate = startDate;
        this.endDate = endDate;
        this.forRegularCustomers = forRegularCustomers;
        this.forBonusCustomers = forBonusCustomers;
    }
}


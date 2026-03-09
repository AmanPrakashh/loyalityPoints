package com.loyality.tracker.Aman_Prakash.model;

public enum AccountLevel {
    BRONZE(0.02),
    SILVER(0.05),
    GOLD(0.07);

    private final double rate;

    AccountLevel(double rate) {
        this.rate = rate;
    }

    public double getRate() {
        return rate;
    }
}

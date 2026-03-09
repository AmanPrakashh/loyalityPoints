package com.loyality.tracker.Aman_Prakash.model;

public enum Tier {
    STARTER(0, 99, 0.0),
    EXPLORER(100, 499, 0.10),
    ACHIEVER(500, 999, 0.20),
    CHAMPION(1000, Integer.MAX_VALUE, 0.50);

    private final int min;
    private final int max;
    private final double bonusRate;

    Tier(int min, int max, double bonusRate) {
        this.min = min;
        this.max = max;
        this.bonusRate = bonusRate;
    }

    public static Tier fromBalance(int balance) {
        for (Tier tier : values()) {
            if (balance >= tier.min && balance <= tier.max) {
                return tier;
            }
        }
        return STARTER;
    }

    public double getBonusRate() {
        return bonusRate;
    }
}

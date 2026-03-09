package com.loyality.tracker.Aman_Prakash.model;


import jakarta.persistence.*;

import java.time.Instant;

@Entity
public class TransactionEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String customerId;
    @Enumerated(EnumType.STRING)
    private TransactionType type;
    private int points;
    private double amount;
    private Instant timestamp;

    public TransactionEvent() {
    }

    public TransactionEvent(String customerId, TransactionType type, int points, double amount) {
        this.customerId = customerId;
        this.type = type;
        this.points = points;
        this.amount = amount;
        this.timestamp = Instant.now();
    }

    public String getCustomerId() {
        return customerId;
    }

    public TransactionType getType() {
        return type;
    }

    public int getPoints() {
        return points;
    }

    public double getAmount() {
        return amount;
    }

    public Instant getTimestamp() {
        return timestamp;
    }
}

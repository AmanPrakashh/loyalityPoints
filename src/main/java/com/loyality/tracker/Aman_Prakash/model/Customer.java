package com.loyality.tracker.Aman_Prakash.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Entity
public class Customer {

    @Id
    private String id;

    @Enumerated(EnumType.STRING)
    private AccountLevel accountLevel;


    protected Customer() {
    }

    public Customer(String id, AccountLevel accountLevel) {
        this.id = id;
        this.accountLevel = accountLevel;
    }

    public String getId() {
        return id;
    }

    public AccountLevel getAccountLevel() {
        return accountLevel;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setAccountLevel(AccountLevel accountLevel) {
        this.accountLevel = accountLevel;
    }
}

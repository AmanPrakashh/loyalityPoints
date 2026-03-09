package com.loyality.tracker.Aman_Prakash.controller;


import com.loyality.tracker.Aman_Prakash.model.Customer;
import com.loyality.tracker.Aman_Prakash.model.TransactionEvent;
import com.loyality.tracker.Aman_Prakash.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCustomer(@PathVariable String id) {
        Customer customer = service.getCustomer(id);
        if (customer == null) return ResponseEntity.notFound().build();
        int balance = service.getBalance(id);
        return ResponseEntity.ok(new CustomerResponse(customer, balance));
    }

    @PostMapping("/{id}/purchases")
    public ResponseEntity<?> recordPurchase(@PathVariable String id, @RequestParam double amount) {
        TransactionEvent event = service.recordPurchase(id, amount);
        return ResponseEntity.ok(event);
    }

    @PostMapping("/{id}/redemptions")
    public ResponseEntity<?> redeem(@PathVariable String id, @RequestParam int points) {
        try {
            TransactionEvent event = service.redeemPoints(id, points);
            return ResponseEntity.ok(event);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{id}/transactions")
    public ResponseEntity<List<TransactionEvent>> getTransactions(@PathVariable String id) {
        return ResponseEntity.ok(service.getTransactions(id));
    }

    record CustomerResponse(Customer customer, int pointsBalance) {
    }
}

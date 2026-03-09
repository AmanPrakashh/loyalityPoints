package com.loyality.tracker.Aman_Prakash.service;

import com.loyality.tracker.Aman_Prakash.model.Customer;
import com.loyality.tracker.Aman_Prakash.model.Tier;
import com.loyality.tracker.Aman_Prakash.model.TransactionEvent;
import com.loyality.tracker.Aman_Prakash.model.TransactionType;
import com.loyality.tracker.Aman_Prakash.repo.CustomerRepository;
import com.loyality.tracker.Aman_Prakash.repo.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository customerRepo;
    private final TransactionRepository txRepo;

    public CustomerService(CustomerRepository customerRepo, TransactionRepository txRepo) {
        this.customerRepo = customerRepo;
        this.txRepo = txRepo;
    }

    public Customer getCustomer(String id) {
        return customerRepo.findById(id).orElse(null);
    }

    public int getBalance(String customerId) {
        return txRepo.findByCustomerId(customerId)
                .stream()
                .mapToInt(tx -> tx.getType() == TransactionType.PURCHASE ? tx.getPoints() : -tx.getPoints())
                .sum();
    }

    public TransactionEvent recordPurchase(String customerId, double amount) {
        Customer customer = getCustomer(customerId);
        int currentBalance = getBalance(customerId);

        int basePoints = (int) Math.floor(amount * customer.getAccountLevel().getRate());
        Tier tier = Tier.fromBalance(currentBalance);
        int bonusPoints = (int) Math.floor(basePoints * tier.getBonusRate());
        int totalPoints = basePoints + bonusPoints;

        TransactionEvent event = new TransactionEvent(customerId, TransactionType.PURCHASE, totalPoints, amount);
        return txRepo.save(event);
    }

    public TransactionEvent redeemPoints(String customerId, int points) {
        int balance = getBalance(customerId);
        if (points > balance) {
            throw new IllegalArgumentException("Insufficient points");
        }
        TransactionEvent event = new TransactionEvent(customerId, TransactionType.REDEMPTION, points, 0);
        return txRepo.save(event);
    }

    public List<TransactionEvent> getTransactions(String customerId) {
        return txRepo.findByCustomerId(customerId);
    }
}

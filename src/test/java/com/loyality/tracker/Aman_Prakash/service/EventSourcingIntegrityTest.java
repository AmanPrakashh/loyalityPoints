package com.loyality.tracker.Aman_Prakash.service;



import com.loyality.tracker.Aman_Prakash.model.AccountLevel;
import com.loyality.tracker.Aman_Prakash.model.Customer;
import com.loyality.tracker.Aman_Prakash.model.TransactionEvent;
import com.loyality.tracker.Aman_Prakash.model.TransactionType;
import com.loyality.tracker.Aman_Prakash.repo.CustomerRepository;
import com.loyality.tracker.Aman_Prakash.repo.TransactionRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EventSourcingIntegrityTest {

    @Test
    void testBalanceCalculatedFromEvents() {
        CustomerRepository customerRepo = Mockito.mock(CustomerRepository.class);
        TransactionRepository txRepo = Mockito.mock(TransactionRepository.class);

        Customer customer = new Customer("cust-999", AccountLevel.GOLD);
        Mockito.when(customerRepo.findById("cust-999")).thenReturn(java.util.Optional.of(customer));

        // Simulate event history: 2 purchases and 1 redemption
        List<TransactionEvent> history = List.of(
                new TransactionEvent("cust-999", TransactionType.PURCHASE, 10, 100),
                new TransactionEvent("cust-999", TransactionType.PURCHASE, 20, 200),
                new TransactionEvent("cust-999", TransactionType.REDEMPTION, 5, 0)
        );
        Mockito.when(txRepo.findByCustomerId("cust-999")).thenReturn(history);

        CustomerService service = new CustomerService(customerRepo, txRepo);

        int balance = service.getBalance("cust-999");

        // Balance = 10 + 20 - 5 = 25
        assertEquals(25, balance);
    }
}

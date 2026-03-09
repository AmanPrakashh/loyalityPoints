package com.loyality.tracker.Aman_Prakash.service;

import com.loyality.tracker.Aman_Prakash.model.*;
import com.loyality.tracker.Aman_Prakash.repo.CustomerRepository;
import com.loyality.tracker.Aman_Prakash.repo.TransactionRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CustomerServiceTests {

    @Test
    void testRecordPurchaseWithBonus() {
        CustomerRepository customerRepo = Mockito.mock(CustomerRepository.class);
        TransactionRepository txRepo = Mockito.mock(TransactionRepository.class);

        Customer customer = new Customer("cust-123", AccountLevel.SILVER);
        Mockito.when(customerRepo.findById("cust-123")).thenReturn(java.util.Optional.of(customer));

        // Pretend the customer already has 150 points from history
        Mockito.when(txRepo.findByCustomerId("cust-123")).thenReturn(List.of(
                new TransactionEvent("cust-123", TransactionType.PURCHASE, 150, 100)
        ));

        Mockito.when(txRepo.save(Mockito.any(TransactionEvent.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        CustomerService service = new CustomerService(customerRepo, txRepo);

        TransactionEvent event = service.recordPurchase("cust-123", 100);

        assertNotNull(event);
        assertEquals(TransactionType.PURCHASE, event.getType());
        // According to the assignment spec: 5 base points + 0 bonus (rounded down) = 5
        assertEquals(5, event.getPoints());
    }

    @Test
    void testRedeemPointsFailsIfInsufficient() {
        CustomerRepository customerRepo = Mockito.mock(CustomerRepository.class);
        TransactionRepository txRepo = Mockito.mock(TransactionRepository.class);

        Customer customer = new Customer("cust-123", AccountLevel.BRONZE);
        Mockito.when(customerRepo.findById("cust-123")).thenReturn(java.util.Optional.of(customer));
        Mockito.when(txRepo.findByCustomerId("cust-123")).thenReturn(List.of());

        CustomerService service = new CustomerService(customerRepo, txRepo);

        assertThrows(IllegalArgumentException.class,
                () -> service.redeemPoints("cust-123", 10));
    }
}

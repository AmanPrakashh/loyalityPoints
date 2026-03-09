package com.loyality.tracker.Aman_Prakash.repo;



import com.loyality.tracker.Aman_Prakash.model.TransactionEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<TransactionEvent, String> {
    List<TransactionEvent> findByCustomerId(String customerId);
}


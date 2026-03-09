package com.loyality.tracker.Aman_Prakash.repo;


import com.loyality.tracker.Aman_Prakash.model.AccountLevel;
import com.loyality.tracker.Aman_Prakash.model.Customer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class CustomerRepositoryTest {

    @Autowired
    private CustomerRepository repo;

    @Test
    void testSaveAndFindCustomer() {
        Customer customer = new Customer("cust-001", AccountLevel.GOLD);
        repo.save(customer);

        Customer found = repo.findById("cust-001").orElse(null);
        assertThat(found).isNotNull();
        assertThat(found.getAccountLevel()).isEqualTo(AccountLevel.GOLD);
    }
}

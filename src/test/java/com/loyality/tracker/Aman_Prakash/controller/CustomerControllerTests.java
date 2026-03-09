package com.loyality.tracker.Aman_Prakash.controller;

import com.loyality.tracker.Aman_Prakash.model.AccountLevel;
import com.loyality.tracker.Aman_Prakash.model.Customer;
import com.loyality.tracker.Aman_Prakash.repo.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
@SpringBootTest
@AutoConfigureMockMvc
class CustomerControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CustomerRepository customerRepo;

    @BeforeEach
    void setup() {
        customerRepo.deleteAll();
        customerRepo.save(new Customer("cust-123", AccountLevel.SILVER));
    }

    @Test
    void testGetCustomerNotFound() throws Exception {
        mockMvc.perform(get("/api/customers/unknown-id"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testRecordPurchase() throws Exception {
        mockMvc.perform(post("/api/customers/cust-123/purchases")
                        .param("amount", "100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.points").value(5)); // Silver base points
    }
}

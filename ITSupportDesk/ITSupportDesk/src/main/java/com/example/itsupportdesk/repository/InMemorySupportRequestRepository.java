package com.example.ITSupportDesk.repository;


import com.example.ITSupportDesk.model.SupportRequest;
import com.example.ITSupportDesk.model.Incident;
import com.example.ITSupportDesk.model.ServiceRequest;
import com.example.ITSupportDesk.model.ChangeRequest;
import com.example.ITSupportDesk.model.Customer;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
@Repository
public class InMemorySupportRequestRepository implements SupportRequestRepository {

    private final Map<Long, SupportRequest> requests =
            new LinkedHashMap<>();

    private long nextId = 1L;

    private final CustomerRepository customerRepository;

    public InMemorySupportRequestRepository(
            CustomerRepository customerRepository) {

        this.customerRepository = customerRepository;

        Customer customer = customerRepository
                .findById(1L)
                .orElseThrow();

        save(new Incident(
                null,
                "Wi-Fi not working",
                "Customer cannot connect to Wi-Fi",
                customer,
                "HIGH"
        ));
    }

    @Override
    public List<SupportRequest> findAll() {
        return List.of();
    }

    @Override
    public Optional<SupportRequest> findById(Long aLong) {
        return Optional.empty();
    }

    @Override
    public SupportRequest save(SupportRequest entity) {
        return null;
    }

    @Override
    public void deleteById(Long aLong) {

    }
}
package com.example.ITSupportDesk.repository;
import com.example.ITSupportDesk.model.Customer;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryCustomerRepository
        implements CustomerRepository {

    private final Map<Long, Customer> customers =
            new LinkedHashMap<>();

    private long nextId = 1L;

    public InMemoryCustomerRepository() {

        save(new Customer(null, "John Smith",
                "john@example.com"));

        save(new Customer(null, "Sarah Jones",
                "sarah@example.com"));

        save(new Customer(null, "Michael Brown",
                "michael@example.com"));

        save(new Customer(null, "Emily Wilson",
                "emily@example.com"));

        save(new Customer(null, "David Taylor",
                "david@example.com"));
    }

    @Override
    public List<Customer> findAll() {
        return new ArrayList<>(customers.values());
    }

    @Override
    public Optional<Customer> findById(Long id) {
        return Optional.ofNullable(customers.get(id));
    }

    @Override
    public Customer save(Customer customer) {

        if (customer.getId() == null) {
            customer.setId(nextId++);
        } else {
            nextId = Math.max(nextId,
                    customer.getId() + 1);
        }

        customers.put(customer.getId(), customer);

        return customer;
    }

    @Override
    public void deleteById(Long id) {
        customers.remove(id);
    }
}
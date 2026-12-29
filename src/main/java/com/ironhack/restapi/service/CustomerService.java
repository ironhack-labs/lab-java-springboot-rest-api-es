package com.ironhack.restapi.service;

import com.ironhack.restapi.exception.CustomerAlreadyExistsException;
import com.ironhack.restapi.exception.CustomerNotFoundException;
import com.ironhack.restapi.model.Customer;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class CustomerService {

    private final List<Customer> customers = new CopyOnWriteArrayList<>();

    public synchronized Customer addCustomer(Customer customer) {
        if (findByEmail(customer.getEmail()).isPresent()) {
            throw new CustomerAlreadyExistsException(customer.getEmail());
        }
        customers.add(customer);
        return customer;
    }

    public List<Customer> getAllCustomers() {
        return List.copyOf(customers);
    }

    public Customer getCustomerByEmail(String email) {
        return findByEmail(email).orElseThrow(() -> new CustomerNotFoundException(email));
    }

    public synchronized Customer updateCustomer(String email, Customer updated) {
        Customer existing = getCustomerByEmail(email);

        boolean emailChanged = !existing.getEmail().equalsIgnoreCase(updated.getEmail());
        if (emailChanged && findByEmail(updated.getEmail()).isPresent()) {
            throw new CustomerAlreadyExistsException(updated.getEmail());
        }

        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setAge(updated.getAge());
        existing.setAddress(updated.getAddress());
        return existing;
    }

    public synchronized void deleteCustomer(String email) {
        customers.remove(getCustomerByEmail(email));
    }

    private Optional<Customer> findByEmail(String email) {
        return customers.stream()
                .filter(customer -> customer.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }
}

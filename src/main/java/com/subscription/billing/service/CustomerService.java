package com.subscription.billing.service;

import com.subscription.billing.domain.CreateCustomerRequest;
import com.subscription.billing.domain.CustomerResponse;
import com.subscription.billing.entity.Customer;
import com.subscription.billing.repository.CustomerRepository;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public CustomerResponse createCustomer(CreateCustomerRequest request) {
        Customer customer = new Customer(request.getName(), request.getEmail());
        Customer saved = customerRepository.save(customer);
        CustomerResponse response = new CustomerResponse(saved.getId(),
                saved.getName(), saved.getEmail());
        return response;
    }
}

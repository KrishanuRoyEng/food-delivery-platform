package com.fooddeliveryplatform.service;

import com.fooddeliveryplatform.entity.Customer;
import java.util.List;

public interface CustomerService {
    Customer createCustomer(Customer entity);
    Customer getCustomerById(Long id);
    List<Customer> getAllCustomers();
    Customer updateCustomer(Long id, Customer entity);
    void deleteCustomer(Long id);
}

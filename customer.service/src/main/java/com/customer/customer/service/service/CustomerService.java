package com.customer.customer.service.service;



import com.customer.customer.service.dto.request.CustomerRequest;
import com.customer.customer.service.dto.response.CustomerResponse;
import java.util.List;

public interface CustomerService {

    CustomerResponse createCustomer(CustomerRequest request);

    CustomerResponse getCustomerById(Long id);

    List<CustomerResponse> getAllCustomers();

    CustomerResponse updateCustomer(Long id, CustomerRequest request);

    void deleteCustomer(Long id);

    CustomerResponse getCustomerByEmail(String email);
}

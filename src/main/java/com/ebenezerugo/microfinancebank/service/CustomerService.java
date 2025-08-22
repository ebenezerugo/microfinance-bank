package com.ebenezerugo.microfinancebank.service;

import com.ebenezerugo.microfinancebank.web.dto.CreateCustomerRequest;
import com.ebenezerugo.microfinancebank.web.dto.CustomerDto;
import com.ebenezerugo.microfinancebank.web.dto.PageResponse;
import org.springframework.data.domain.Pageable;

public interface CustomerService {
    CustomerDto createCustomer(CreateCustomerRequest request);
    CustomerDto getCustomer(Long id);
    PageResponse<CustomerDto> listCustomers(Pageable pageable);
}

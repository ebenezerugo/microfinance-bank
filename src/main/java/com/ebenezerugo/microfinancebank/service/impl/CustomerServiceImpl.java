package com.ebenezerugo.microfinancebank.service.impl;

import com.ebenezerugo.microfinancebank.domain.entity.Account;
import com.ebenezerugo.microfinancebank.domain.entity.Customer;
import com.ebenezerugo.microfinancebank.domain.repository.CustomerRepository;
import com.ebenezerugo.microfinancebank.service.CustomerService;
import com.ebenezerugo.microfinancebank.web.dto.AccountDto;
import com.ebenezerugo.microfinancebank.web.dto.CreateCustomerRequest;
import com.ebenezerugo.microfinancebank.web.dto.CustomerDto;
import com.ebenezerugo.microfinancebank.web.dto.PageResponse;
import com.ebenezerugo.microfinancebank.web.exception.BadRequestException;
import com.ebenezerugo.microfinancebank.web.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service @RequiredArgsConstructor @Transactional(readOnly = true)
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;

    @Override @Transactional
    public CustomerDto createCustomer(CreateCustomerRequest request){
        if(customerRepository.existsByEmail(request.email())) throw new BadRequestException("Email already in use");
        Customer c = Customer.builder().firstName(request.firstName()).lastName(request.lastName())
                .email(request.email()).phoneNumber(request.phoneNumber()).build();
        c = customerRepository.save(c);
        return toDto(c);
    }

    @Override
    public CustomerDto getCustomer(Long id){
        Customer c = customerRepository.findById(id).orElseThrow(() -> new NotFoundException("Customer not found"));
        return toDto(c);
    }

    @Override
    public PageResponse<CustomerDto> listCustomers(Pageable pageable){
        Page<Customer> page = customerRepository.findAll(pageable);
        List<CustomerDto> items = page.getContent().stream().map(this::toDto).toList();
        return new PageResponse<>(items, page.getNumber(), page.getSize(), page.getTotalElements(), page.getTotalPages(), page.isFirst(), page.isLast());
    }

    private CustomerDto toDto(Customer c){
        List<AccountDto> accounts = c.getAccounts()==null? List.of() : c.getAccounts().stream().map(this::toDto).toList();
        return new CustomerDto(c.getId(), c.getFirstName(), c.getLastName(), c.getEmail(), c.getPhoneNumber(), accounts);
    }

    private AccountDto toDto(Account a){ return new AccountDto(a.getId(), a.getAccountNumber(), a.getBalance(), a.getCustomer().getId()); }
}

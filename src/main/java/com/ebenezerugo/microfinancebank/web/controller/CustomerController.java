package com.ebenezerugo.microfinancebank.web.controller;

import com.ebenezerugo.microfinancebank.service.CustomerService;
import com.ebenezerugo.microfinancebank.web.dto.CreateCustomerRequest;
import com.ebenezerugo.microfinancebank.web.dto.CustomerDto;
import com.ebenezerugo.microfinancebank.web.dto.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController @RequiredArgsConstructor @RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerService customerService;

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public CustomerDto create(@RequestBody @Valid CreateCustomerRequest request){ return customerService.createCustomer(request); }

    @GetMapping("/{id}") public CustomerDto get(@PathVariable Long id){ return customerService.getCustomer(id); }

    @GetMapping public PageResponse<CustomerDto> list(@PageableDefault(size=20) Pageable pageable){ return customerService.listCustomers(pageable); }
}

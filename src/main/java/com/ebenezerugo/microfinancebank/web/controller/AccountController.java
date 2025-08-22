package com.ebenezerugo.microfinancebank.web.controller;

import com.ebenezerugo.microfinancebank.service.AccountService;
import com.ebenezerugo.microfinancebank.web.dto.AccountDto;
import com.ebenezerugo.microfinancebank.web.dto.CreateAccountRequest;
import com.ebenezerugo.microfinancebank.web.dto.MoneyRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController @RequiredArgsConstructor @RequestMapping("/api/accounts")
public class AccountController {
    private final AccountService accountService;

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public AccountDto create(@RequestBody @Valid CreateAccountRequest request){ return accountService.createAccount(request); }

    @GetMapping("/{id}") public AccountDto get(@PathVariable Long id){ return accountService.getAccount(id); }

    @PatchMapping("/{id}/deposit") public AccountDto deposit(@PathVariable Long id, @RequestBody @Valid MoneyRequest request){ return accountService.deposit(id, request.amount()); }

    @PatchMapping("/{id}/withdraw") public AccountDto withdraw(@PathVariable Long id, @RequestBody @Valid MoneyRequest request){ return accountService.withdraw(id, request.amount()); }
}

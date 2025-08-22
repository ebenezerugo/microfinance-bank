package com.ebenezerugo.microfinancebank.service.impl;

import com.ebenezerugo.microfinancebank.domain.entity.Account;
import com.ebenezerugo.microfinancebank.domain.entity.Customer;
import com.ebenezerugo.microfinancebank.domain.repository.AccountRepository;
import com.ebenezerugo.microfinancebank.domain.repository.CustomerRepository;
import com.ebenezerugo.microfinancebank.service.AccountService;
import com.ebenezerugo.microfinancebank.util.AccountNumberGenerator;
import com.ebenezerugo.microfinancebank.web.dto.AccountDto;
import com.ebenezerugo.microfinancebank.web.dto.CreateAccountRequest;
import com.ebenezerugo.microfinancebank.web.exception.BadRequestException;
import com.ebenezerugo.microfinancebank.web.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Objects;

@Service @RequiredArgsConstructor @Transactional(readOnly = true)
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final AccountNumberGenerator accountNumberGenerator;

    @Override @Transactional
    public AccountDto createAccount(CreateAccountRequest request){
        Customer customer = customerRepository.findById(request.customerId()).orElseThrow(() -> new NotFoundException("Customer not found"));
        String accNo;
        do { accNo = accountNumberGenerator.generate(); } while (accountRepository.findByAccountNumber(accNo).isPresent());
        Account account = Account.builder().accountNumber(accNo).balance(BigDecimal.ZERO).customer(customer).build();
        account = accountRepository.save(account);
        return toDto(account);
    }

    @Override
    public AccountDto getAccount(Long id){
        Account account = accountRepository.findById(id).orElseThrow(() -> new NotFoundException("Account not found"));
        return toDto(account);
    }

    @Override @Transactional
    public AccountDto deposit(Long accountId, BigDecimal amount){
        requirePositive(amount);
        Account a = accountRepository.findById(accountId).orElseThrow(() -> new NotFoundException("Account not found"));
        a.setBalance(a.getBalance().add(amount));
        return toDto(a);
    }

    @Override @Transactional
    public AccountDto withdraw(Long accountId, BigDecimal amount){
        requirePositive(amount);
        Account a = accountRepository.findById(accountId).orElseThrow(() -> new NotFoundException("Account not found"));
        BigDecimal newBal = a.getBalance().subtract(amount);
        if(newBal.signum()<0) throw new BadRequestException("Insufficient funds: overdraft not allowed");
        a.setBalance(newBal);
        return toDto(a);
    }

    private void requirePositive(BigDecimal amount){ if(Objects.isNull(amount) || amount.signum()<=0) throw new BadRequestException("Amount must be greater than zero"); }

    private AccountDto toDto(Account a){ return new AccountDto(a.getId(), a.getAccountNumber(), a.getBalance(), a.getCustomer().getId()); }
}

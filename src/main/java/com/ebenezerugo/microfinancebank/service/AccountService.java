package com.ebenezerugo.microfinancebank.service;

import com.ebenezerugo.microfinancebank.web.dto.AccountDto;
import com.ebenezerugo.microfinancebank.web.dto.CreateAccountRequest;
import java.math.BigDecimal;

public interface AccountService {
    AccountDto createAccount(CreateAccountRequest request);
    AccountDto getAccount(Long id);
    AccountDto deposit(Long accountId, BigDecimal amount);
    AccountDto withdraw(Long accountId, BigDecimal amount);
}

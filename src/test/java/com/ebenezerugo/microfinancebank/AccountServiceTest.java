package com.ebenezerugo.microfinancebank;

import com.ebenezerugo.microfinancebank.domain.entity.Account;
import com.ebenezerugo.microfinancebank.domain.entity.Customer;
import com.ebenezerugo.microfinancebank.domain.repository.AccountRepository;
import com.ebenezerugo.microfinancebank.domain.repository.CustomerRepository;
import com.ebenezerugo.microfinancebank.service.impl.AccountServiceImpl;
import com.ebenezerugo.microfinancebank.util.AccountNumberGenerator;
import com.ebenezerugo.microfinancebank.web.dto.AccountDto;
import com.ebenezerugo.microfinancebank.web.dto.CreateAccountRequest;
import com.ebenezerugo.microfinancebank.web.exception.BadRequestException;
import com.ebenezerugo.microfinancebank.web.exception.NotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AccountServiceTest {

    @Mock
    private AccountRepository accountRepository;
    @Mock
    private CustomerRepository customerRepository;
    @Mock
    private AccountNumberGenerator accountNumberGenerator;

    @InjectMocks
    private AccountServiceImpl accountService;

    private Customer customer;

    @BeforeEach
    void setup() {
        customer = Customer.builder().id(1L).firstName("A").lastName("B").email("a@b.com").phoneNumber("123").build();
    }

    @Test
    void createAccount_ok() {
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(accountNumberGenerator.generate()).thenReturn("1234567890");
        when(accountRepository.findByAccountNumber("1234567890")).thenReturn(Optional.empty());
        when(accountRepository.save(ArgumentMatchers.any(Account.class))).thenAnswer(inv -> {
            Account a = inv.getArgument(0);
            a.setId(5L);
            return a;
        });

        AccountDto dto = accountService.createAccount(new CreateAccountRequest(1L));
        assertEquals("1234567890", dto.accountNumber());
        assertEquals(0, dto.balance().compareTo(BigDecimal.ZERO));
        assertEquals(1L, dto.customerId());
    }

    @Test
    void deposit_ok() {
        Account acc = Account.builder().id(2L).accountNumber("111").balance(BigDecimal.TEN).customer(customer).build();
        when(accountRepository.findById(2L)).thenReturn(Optional.of(acc));

        AccountDto dto = accountService.deposit(2L, new BigDecimal("2.50"));
        assertEquals(0, dto.balance().compareTo(new BigDecimal("12.50")));
    }

    @Test
    void deposit_rejectNonPositive() {
        assertThrows(BadRequestException.class, () -> accountService.deposit(2L, BigDecimal.ZERO));
    }

    @Test
    void withdraw_ok() {
        Account acc = Account.builder().id(2L).accountNumber("111").balance(new BigDecimal("100.00")).customer(customer).build();
        when(accountRepository.findById(2L)).thenReturn(Optional.of(acc));

        AccountDto dto = accountService.withdraw(2L, new BigDecimal("30.00"));
        assertEquals(0, dto.balance().compareTo(new BigDecimal("70.00")));
    }

    @Test
    void withdraw_overdraftNotAllowed() {
        Account acc = Account.builder().id(2L).accountNumber("111").balance(new BigDecimal("10.00")).customer(customer).build();
        when(accountRepository.findById(2L)).thenReturn(Optional.of(acc));

        assertThrows(BadRequestException.class, () -> accountService.withdraw(2L, new BigDecimal("20.00")));
    }

    @Test
    void getAccount_notFound() {
        when(accountRepository.findById(9L)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class, () -> accountService.getAccount(9L));
    }
}

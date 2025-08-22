package com.ebenezerugo.microfinancebank.web.dto;
import java.math.BigDecimal;

public record AccountDto(Long id, String accountNumber, BigDecimal balance, Long customerId) {}

package com.ebenezerugo.microfinancebank.web.dto;
import java.util.List;

public record CustomerDto(Long id, String firstName, String lastName, String email, String phoneNumber, List<AccountDto> accounts) {}

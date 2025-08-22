package com.ebenezerugo.microfinancebank.web.dto;
import jakarta.validation.constraints.NotNull;

public record CreateAccountRequest(@NotNull Long customerId) {}

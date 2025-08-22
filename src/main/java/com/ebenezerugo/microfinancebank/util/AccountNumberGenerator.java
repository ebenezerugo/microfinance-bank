package com.ebenezerugo.microfinancebank.util;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class AccountNumberGenerator {
    private static final SecureRandom random = new SecureRandom();
    public String generate() {
        long base = 1_000_000_000L + (Math.abs(random.nextLong()) % 9_000_000_000L);
        return Long.toString(base);
    }
}

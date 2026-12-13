package com.yashik.shockpulse.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Customer {
    private final String customerId;
    private final String name;
    private final BigDecimal walletBalance;

    public Customer(String customerId, String name, BigDecimal walletBalance) {
        String normalizedId = customerId == null ? "" : customerId.trim().toUpperCase();
        String normalizedName = name == null ? "" : name.trim();
        if (normalizedId.isBlank() || normalizedId.length() > 20) {
            throw new IllegalArgumentException("Customer ID must contain between 1 and 20 characters.");
        }
        if (normalizedName.isBlank() || normalizedName.length() > 100) {
            throw new IllegalArgumentException("Customer name must contain between 1 and 100 characters.");
        }
        if (walletBalance == null || walletBalance.signum() < 0) {
            throw new IllegalArgumentException("Wallet balance cannot be negative.");
        }

        BigDecimal normalizedBalance;
        try {
            normalizedBalance = walletBalance.setScale(2, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("Wallet balance can have at most two decimal places.", e);
        }
        if (normalizedBalance.precision() > 10) {
            throw new IllegalArgumentException("Wallet balance exceeds the supported maximum.");
        }

        this.customerId = normalizedId;
        this.name = normalizedName;
        this.walletBalance = normalizedBalance;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getWalletBalance() {
        return walletBalance;
    }
}

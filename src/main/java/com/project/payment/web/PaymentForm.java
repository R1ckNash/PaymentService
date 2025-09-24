package com.project.payment.web;

import com.project.payment.domain.Currency;
import com.project.payment.domain.PaymentType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record PaymentForm(
        @NotNull(message = "Enter amount")
        @DecimalMin(value = "0.01", message = "Amount should be more than 0")
        BigDecimal amount,

        @NotBlank(message = "Enter reference Id")
        String referenceId
) {}
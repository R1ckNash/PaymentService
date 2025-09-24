package com.project.payment.domain;

import java.math.BigDecimal;

public record PaymentRequest(PaymentType paymentType,
                             BigDecimal amount,
                             Currency currency,
                             Customer customer) {}

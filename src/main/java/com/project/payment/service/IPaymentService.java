package com.project.payment.service;

import java.math.BigDecimal;
import java.net.URI;

public interface IPaymentService {
    URI createPaymentCheckoutUrl(BigDecimal amount, String referenceId);
}

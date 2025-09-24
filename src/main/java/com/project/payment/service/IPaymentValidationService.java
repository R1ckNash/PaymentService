package com.project.payment.service;

import com.project.payment.domain.PaymentResponse;

public interface IPaymentValidationService {
    void validatePayment(PaymentResponse payment);
}

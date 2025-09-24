package com.project.payment.service.impl;

import com.project.payment.domain.PaymentResponse;
import com.project.payment.exception.PaymentException;
import com.project.payment.service.IPaymentValidationService;
import org.springframework.stereotype.Service;

@Service
public class PaymentValidationService implements IPaymentValidationService {

    @Override
    public void validatePayment(PaymentResponse payment) {
        var result = payment != null ? payment.result() : null;
        var redirectUrl = result != null ? result.redirectUrl() : null;
        if (redirectUrl == null || redirectUrl.isBlank()) {
            throw new PaymentException("Empty redirectUrl");
        }
    }
}

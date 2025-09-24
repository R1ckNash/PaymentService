package com.project.payment.service.impl;

import com.project.payment.client.PaymentApiClient;
import com.project.payment.domain.Currency;
import com.project.payment.domain.PaymentResponse;
import com.project.payment.domain.PaymentType;
import com.project.payment.exception.PaymentException;
import com.project.payment.service.IPaymentService;
import com.project.payment.service.IPaymentValidationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.net.URI;

@Service
public class PaymentService implements IPaymentService {
    private final PaymentApiClient client;
    private final IPaymentValidationService validationService;

    @Autowired
    public PaymentService(PaymentApiClient client, IPaymentValidationService validationService) {
        this.client = client;
        this.validationService = validationService;
    }

    public URI createPaymentCheckoutUrl(BigDecimal amount, String referenceId) {
        try {
            var payment = createPayment(amount, PaymentType.DEPOSIT, Currency.EUR, referenceId);
            var url = getPaymentRedirectUrl(payment);
            return URI.create(url);
        } catch (Exception e) {
            throw new PaymentException("Could not create a payment: " + e.getMessage(), e);
        }
    }

    private PaymentResponse createPayment(BigDecimal amount, PaymentType paymentType, Currency currency, String referenceId) {
        return client.createPayment(paymentType, amount, currency, referenceId);
    }

    private String getPaymentRedirectUrl(PaymentResponse payment) {
        validationService.validatePayment(payment);
        return payment.result().redirectUrl();
    }

}

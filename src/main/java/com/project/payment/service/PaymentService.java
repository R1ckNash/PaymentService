package com.project.payment.service;

import com.project.payment.client.PaymentApiClient;
import com.project.payment.domain.Currency;
import com.project.payment.domain.PaymentResponse;
import com.project.payment.domain.PaymentType;
import com.project.payment.exception.PaymentException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.net.URI;

@Service
public class PaymentService {
    private final PaymentApiClient client;

    @Autowired
    public PaymentService(PaymentApiClient client) {
        this.client = client;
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
        validatePayment(payment);
        return payment.result().redirectUrl();
    }

    private void validatePayment(PaymentResponse payment) {
        var result = payment != null ? payment.result() : null;
        var redirectUrl = result != null ? result.redirectUrl() : null;
        if (redirectUrl == null || redirectUrl.isBlank()) {
            throw new PaymentException("Empty redirectUrl");
        }
    }
}

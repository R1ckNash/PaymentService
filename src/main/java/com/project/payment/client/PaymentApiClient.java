package com.project.payment.client;

import com.project.payment.domain.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;

@Component
public class PaymentApiClient {
    private static final Logger log = LoggerFactory.getLogger(PaymentApiClient.class);
    private final RestClient restClient;

    @Autowired
    public PaymentApiClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public PaymentResponse createPayment(PaymentType paymentType, BigDecimal amount, Currency currency, String referenceId) {
        // customer and reference id added because validation says: reference id must not be null
        var body = new PaymentRequest(paymentType, amount, currency, new Customer(referenceId));
        try {
            return restClient.post()
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(body)
                    .retrieve()
                    .body(PaymentResponse.class);
        } catch (HttpStatusCodeException e) {
            var responseBody = e.getResponseBodyAsString();
            log.info("API error: status={}, body={}", e.getStatusCode(), responseBody);
            throw new RuntimeException("Error API: " + e.getStatusText());
        } catch (Exception e) {
            log.error("Unexpected error calling createPayment", e);
            throw e;
        }
    }
}

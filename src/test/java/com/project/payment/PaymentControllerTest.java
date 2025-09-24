package com.project.payment;

import com.project.payment.service.IPaymentService;
import com.project.payment.web.PaymentController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.net.URI;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = PaymentController.class)
class PaymentControllerTest {

    @Autowired
    MockMvc mvc;
    @MockBean
    IPaymentService paymentService;

    @Test
    void invalidInput_showsValidationErrors() throws Exception {
        mvc.perform(post("/pay")
                        .param("amount", "0")
                        .param("referenceId", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(model().attributeHasFieldErrors("form", "amount"))
                .andExpect(model().attributeHasFieldErrors("form", "referenceId"));
    }

    @Test
    void validInput_redirectsToGateway() throws Exception {
        when(paymentService.createPaymentCheckoutUrl(
                eq(new BigDecimal("10.00")), eq("user-123")))
                .thenReturn(URI.create("https://engine-sandbox.pay.tech/mu/payment/abc123"));

        mvc.perform(post("/pay")
                        .param("amount", "10.00")
                        .param("referenceId", "user-123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("https://engine-sandbox.pay.tech/mu/payment/abc123"));
    }
}
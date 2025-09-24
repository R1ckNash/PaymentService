package com.project.payment.config;

import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "payment.api")
public record PaymentApiProperties(
        @NotBlank String url,
        @NotBlank String bearerToken
) {}

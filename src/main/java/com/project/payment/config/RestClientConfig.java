package com.project.payment.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import java.net.http.HttpClient;
import java.time.Duration;

@Configuration
@EnableConfigurationProperties(PaymentApiProperties.class)
public class RestClientConfig {

    @Bean
    HttpClient paymentHttpClient() {
        return HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_2)
                .connectTimeout(Duration.ofSeconds(3))
                .build();
    }

    @Bean
    ClientHttpRequestFactory paymentRequestFactory(HttpClient paymentHttpClient) {
        return new JdkClientHttpRequestFactory(paymentHttpClient);
    }

    @Bean
    RestClient paymentRestClient(PaymentApiProperties props,
                                 ClientHttpRequestFactory paymentRequestFactory) {
        return RestClient.builder()
                .requestFactory(paymentRequestFactory)
                .baseUrl(props.url())
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + props.bearerToken())
                .build();
    }

}

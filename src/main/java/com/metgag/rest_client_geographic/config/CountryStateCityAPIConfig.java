package com.metgag.rest_client_geographic.config;

import com.metgag.rest_client_geographic.config.property.CountryStateCityAPIProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

@Configuration
@RequiredArgsConstructor
public class CountryStateCityAPIConfig {

    private final CountryStateCityAPIProperties properties;

    @Bean
    public RestClient cscRestClient() {
        var factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(properties.connectTimeout() * 1000);
        factory.setReadTimeout(properties.readTimeout() * 1000);

        return RestClient.builder()
                .requestFactory(factory)
                .baseUrl(properties.baseUrl())
                .defaultHeader("X-CSCAPI-KEY", properties.apiKey())
                .build();
    }
}

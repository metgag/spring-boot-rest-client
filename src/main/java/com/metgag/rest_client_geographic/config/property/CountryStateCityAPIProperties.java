package com.metgag.rest_client_geographic.config.property;

import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "client.csc")
public record CountryStateCityAPIProperties(
        @NotBlank String baseUrl, @NotBlank String apiKey, Integer readTimeout, Integer connectTimeout) {}

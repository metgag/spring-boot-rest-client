package com.metgag.rest_client_geographic;

import com.metgag.rest_client_geographic.config.property.CountryStateCityAPIProperties;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(CountryStateCityAPIProperties.class)
@RequiredArgsConstructor
@Slf4j
public class RestClientGeographicApplication {

    private final CountryStateCityAPIProperties cscProps;

    public static void main(String[] args) {
        SpringApplication.run(RestClientGeographicApplication.class, args);
    }

    @PostConstruct
    private void logProps() {
        log.info("cscProps: {}", cscProps);
    }
}

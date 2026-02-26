package com.metgag.rest_client_geographic.service.impl;

import com.metgag.rest_client_geographic.dto.response.GetCountryStatesResponse;
import com.metgag.rest_client_geographic.dto.response.StateView;
import com.metgag.rest_client_geographic.service.CountryStatesCityService;
import com.metgag.rest_client_geographic.util.GeographicUtils;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
public class CountryStatesServiceImpl implements CountryStatesCityService {

    private final RestClient cscRestClient;

    @Override
    public GetCountryStatesResponse fetchCountryStates(String iso2Country) {
        StateView[] states = cscRestClient
                .get()
                .uri(urlBuilder ->
                        urlBuilder.path("/countries/{iso2Country}/states").build(iso2Country))
                .retrieve()
                .body(StateView[].class);

        return GetCountryStatesResponse.builder()
                .country(GeographicUtils.iso2ToCountryName(iso2Country))
                .iso2(iso2Country)
                .states(List.of(states))
                .build();
    }
}

package com.metgag.rest_client_geographic.service;

import com.metgag.rest_client_geographic.dto.response.GetCountryStatesResponse;

public interface CountryStatesCityService {

    GetCountryStatesResponse fetchCountryStates(String iso2Country);
}

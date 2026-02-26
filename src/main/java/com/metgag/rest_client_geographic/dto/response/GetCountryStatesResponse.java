package com.metgag.rest_client_geographic.dto.response;

import java.util.List;
import lombok.Builder;

@Builder
public record GetCountryStatesResponse(String country, String iso2, List<StateView> states) {}

package com.metgag.rest_client_geographic.controller;

import com.metgag.rest_client_geographic.dto.response.ApiResponse;
import com.metgag.rest_client_geographic.dto.response.GetCountryStatesResponse;
import com.metgag.rest_client_geographic.service.CountryStatesCityService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/client")
@RequiredArgsConstructor
@Slf4j
public class GeographicController {

    private final CountryStatesCityService cscService;

    @GetMapping("/countries/{iso2Country}/states")
    public ResponseEntity<ApiResponse<GetCountryStatesResponse>> fetchCountryStates(@PathVariable String iso2Country) {
        log.info("\niso2Country: " + iso2Country);

        GetCountryStatesResponse resp = cscService.fetchCountryStates(iso2Country);
        return ResponseEntity.ok(ApiResponse.ok("States retrieved successfully", resp));
    }
}

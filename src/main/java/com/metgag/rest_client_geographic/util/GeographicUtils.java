package com.metgag.rest_client_geographic.util;

import java.util.Locale;

public class GeographicUtils {

    public static String iso2ToCountryName(String iso2Country) {
        if (iso2Country == null || iso2Country.isBlank()) return "";

        Locale locale =
                new Locale.Builder().setRegion(iso2Country.toUpperCase()).build();
        return locale.getDisplayCountry();
    }
}

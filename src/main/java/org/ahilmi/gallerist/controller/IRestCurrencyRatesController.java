package org.ahilmi.gallerist.controller;

import org.ahilmi.gallerist.dto.CurrencyRatesResponse;

public interface IRestCurrencyRatesController {

    RootEntity<CurrencyRatesResponse> getCurrencyRates(String startDate , String endDate);
}


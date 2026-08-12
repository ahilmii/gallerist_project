package org.ahilmi.gallerist.service;

import org.ahilmi.gallerist.dto.CurrencyRatesResponse;

public interface ICurrencyRatesService {

    CurrencyRatesResponse getCurrencyRates(String startDate , String endDate);
}

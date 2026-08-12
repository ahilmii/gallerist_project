package org.ahilmi.gallerist.controller.impl;

import org.ahilmi.gallerist.controller.IRestCurrencyRatesController;
import org.ahilmi.gallerist.controller.RestBaseController;
import org.ahilmi.gallerist.controller.RootEntity;
import org.ahilmi.gallerist.dto.CurrencyRatesResponse;
import org.ahilmi.gallerist.service.ICurrencyRatesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/api/")
public class RestCurrencyRatesControllerImpl extends RestBaseController implements IRestCurrencyRatesController {

    @Autowired
    private ICurrencyRatesService currencyRatesService;

    @GetMapping("/currency-rates")
    @Override
    public RootEntity<CurrencyRatesResponse> getCurrencyRates(
            @RequestParam("startDate") String startDate, @RequestParam("startDate") String endDate) {
        return ok(currencyRatesService.getCurrencyRates(startDate, endDate));
    }

}

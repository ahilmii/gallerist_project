package org.ahilmi.gallerist.controller.impl;

import jakarta.validation.Valid;
import org.ahilmi.gallerist.controller.IRestAddressController;
import org.ahilmi.gallerist.controller.RestBaseController;
import org.ahilmi.gallerist.controller.RootEntity;
import org.ahilmi.gallerist.dto.DtoAddress;
import org.ahilmi.gallerist.dto.DtoAddressIU;
import org.ahilmi.gallerist.service.IAddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/api/address")
public class RestAddressControllerImpl extends RestBaseController implements IRestAddressController {

    @Autowired
    private IAddressService addressService;

    @PostMapping("/save")
    @Override
    public RootEntity<DtoAddress> saveAddress(@Valid @RequestBody DtoAddressIU dtoAddressIU) {
        return ok(addressService.saveAddress(dtoAddressIU));
    }

}


package org.ahilmi.gallerist.controller.impl;


import jakarta.validation.Valid;
import org.ahilmi.gallerist.controller.IRestCustomerController;
import org.ahilmi.gallerist.controller.RestBaseController;
import org.ahilmi.gallerist.controller.RootEntity;
import org.ahilmi.gallerist.dto.DtoCustomer;
import org.ahilmi.gallerist.dto.DtoCustomerIU;
import org.ahilmi.gallerist.service.ICustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/api/customer")
public class RestCustomerControllerImpl extends RestBaseController implements IRestCustomerController {

    @Autowired
    private ICustomerService customerService;

    @PostMapping("/save")
    @Override
    public RootEntity<DtoCustomer> saveCustomer(@Valid @RequestBody DtoCustomerIU dtoCustomerIU) {
        return ok(customerService.saveCustomer(dtoCustomerIU));
    }

}

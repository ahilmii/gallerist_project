package org.ahilmi.gallerist.controller;

import org.ahilmi.gallerist.dto.DtoCustomer;
import org.ahilmi.gallerist.dto.DtoCustomerIU;

public interface IRestCustomerController {

    RootEntity<DtoCustomer> saveCustomer(DtoCustomerIU dtoCustomerIU);
}

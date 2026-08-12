package org.ahilmi.gallerist.service;

import org.ahilmi.gallerist.dto.DtoCustomer;
import org.ahilmi.gallerist.dto.DtoCustomerIU;

public interface ICustomerService {

    public DtoCustomer saveCustomer(DtoCustomerIU dtoCustomerIU);
}


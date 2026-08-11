package org.ahilmi.gallerist.service;

import org.ahilmi.gallerist.dto.DtoAddress;
import org.ahilmi.gallerist.dto.DtoAddressIU;

public interface IAddressService {

    public DtoAddress saveAddress(DtoAddressIU dtoAddressIU);
}


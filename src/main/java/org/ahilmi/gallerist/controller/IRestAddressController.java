package org.ahilmi.gallerist.controller;

import org.ahilmi.gallerist.dto.DtoAddress;
import org.ahilmi.gallerist.dto.DtoAddressIU;

public interface IRestAddressController {

    RootEntity<DtoAddress> saveAddress(DtoAddressIU dtoAddressIU);
}


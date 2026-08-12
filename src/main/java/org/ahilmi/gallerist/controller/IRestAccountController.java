package org.ahilmi.gallerist.controller;

import org.ahilmi.gallerist.dto.DtoAccount;
import org.ahilmi.gallerist.dto.DtoAccountIU;

public interface IRestAccountController {

    RootEntity<DtoAccount> saveAccount(DtoAccountIU dtoAccountIU);
}


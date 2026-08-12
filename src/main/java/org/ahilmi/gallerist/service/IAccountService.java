package org.ahilmi.gallerist.service;

import org.ahilmi.gallerist.dto.DtoAccount;
import org.ahilmi.gallerist.dto.DtoAccountIU;

public interface IAccountService {

    public DtoAccount saveAccount(DtoAccountIU dtoAccountIU);
}


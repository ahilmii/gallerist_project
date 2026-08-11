package org.ahilmi.gallerist.controller;

import org.ahilmi.gallerist.dto.AuthRequest;
import org.ahilmi.gallerist.dto.DtoUser;

public interface IRestAuthenticationController {
    public RootEntity<DtoUser> register(AuthRequest input);
}

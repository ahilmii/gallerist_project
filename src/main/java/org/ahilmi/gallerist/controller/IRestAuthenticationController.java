package org.ahilmi.gallerist.controller;

import org.ahilmi.gallerist.dto.AuthRequest;
import org.ahilmi.gallerist.dto.AuthResponse;
import org.ahilmi.gallerist.dto.DtoUser;
import org.ahilmi.gallerist.dto.RefreshTokenRequest;

public interface IRestAuthenticationController {
    RootEntity<DtoUser> register(AuthRequest input);

    RootEntity<AuthResponse> authenticate(AuthRequest input);

    RootEntity<AuthResponse> refreshToken(RefreshTokenRequest input);

}

package org.ahilmi.gallerist.service;
import org.ahilmi.gallerist.dto.AuthRequest;
import org.ahilmi.gallerist.dto.AuthResponse;
import org.ahilmi.gallerist.dto.DtoUser;
import org.ahilmi.gallerist.dto.RefreshTokenRequest;

public interface IAuthenticationService {

    DtoUser register(AuthRequest input);

    AuthResponse authenticate(AuthRequest input);

    AuthResponse refreshToken(RefreshTokenRequest input);
}

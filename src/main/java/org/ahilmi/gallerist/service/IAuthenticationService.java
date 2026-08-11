package org.ahilmi.gallerist.service;
import org.ahilmi.gallerist.dto.AuthRequest;
import org.ahilmi.gallerist.dto.DtoUser;

public interface IAuthenticationService {

    public DtoUser register(AuthRequest input);

}

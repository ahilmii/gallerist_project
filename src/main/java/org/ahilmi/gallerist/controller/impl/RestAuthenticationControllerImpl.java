package org.ahilmi.gallerist.controller.impl;

import jakarta.validation.Valid;
import org.ahilmi.gallerist.controller.IRestAuthenticationController;
import org.ahilmi.gallerist.controller.RestBaseController;
import org.ahilmi.gallerist.controller.RootEntity;
import org.ahilmi.gallerist.dto.AuthRequest;
import org.ahilmi.gallerist.dto.AuthResponse;
import org.ahilmi.gallerist.dto.DtoUser;
import org.ahilmi.gallerist.dto.RefreshTokenRequest;
import org.ahilmi.gallerist.service.IAuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RestAuthenticationControllerImpl extends RestBaseController implements IRestAuthenticationController {


    @Autowired
    private IAuthenticationService authenticationService;

    @PostMapping("/register")
    @Override
    public RootEntity<DtoUser> register(@Valid @RequestBody AuthRequest input) {
        return ok(authenticationService.register(input));
    }

    @PostMapping("/authenticate")
    @Override
    public RootEntity<AuthResponse> authenticate(@Valid @RequestBody AuthRequest input) {
        return ok(authenticationService.authenticate(input));
    }

    @PostMapping("/refreshToken")
    @Override
    public RootEntity<AuthResponse> refreshToken(@Valid @RequestBody RefreshTokenRequest input) {
        return ok(authenticationService.refreshToken(input));
    }

}
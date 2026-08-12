package org.ahilmi.gallerist.controller.impl;

import jakarta.validation.Valid;
import org.ahilmi.gallerist.controller.IRestCarController;
import org.ahilmi.gallerist.controller.RestBaseController;
import org.ahilmi.gallerist.controller.RootEntity;
import org.ahilmi.gallerist.dto.DtoCar;
import org.ahilmi.gallerist.dto.DtoCarIU;
import org.ahilmi.gallerist.service.ICarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/api/car")
public class RestCarControllerImpl extends RestBaseController implements IRestCarController {

    @Autowired
    private ICarService carService;

    @PostMapping("/save")
    @Override
    public RootEntity<DtoCar> saveCar(@Valid @RequestBody DtoCarIU dtoCarIU) {
        return ok(carService.saveCar(dtoCarIU));
    }

}
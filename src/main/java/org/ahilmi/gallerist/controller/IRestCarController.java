package org.ahilmi.gallerist.controller;

import org.ahilmi.gallerist.dto.DtoCar;
import org.ahilmi.gallerist.dto.DtoCarIU;

public interface IRestCarController {
    RootEntity<DtoCar> saveCar(DtoCarIU dtoCarIU);
}

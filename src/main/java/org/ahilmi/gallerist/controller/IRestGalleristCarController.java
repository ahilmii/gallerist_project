package org.ahilmi.gallerist.controller;

import org.ahilmi.gallerist.dto.DtoGalleristCar;
import org.ahilmi.gallerist.dto.DtoGalleristCarIU;

public interface IRestGalleristCarController {

    RootEntity<DtoGalleristCar> saveGalleristCar(DtoGalleristCarIU dtoGalleristCarIU);
}

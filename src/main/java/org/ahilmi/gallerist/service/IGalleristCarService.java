package org.ahilmi.gallerist.service;

import org.ahilmi.gallerist.dto.DtoGalleristCar;
import org.ahilmi.gallerist.dto.DtoGalleristCarIU;

public interface IGalleristCarService {

    DtoGalleristCar saveGalleristCar(DtoGalleristCarIU dtoGalleristCarIU);
}


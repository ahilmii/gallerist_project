package org.ahilmi.gallerist.service;

import org.ahilmi.gallerist.dto.DtoCar;
import org.ahilmi.gallerist.dto.DtoCarIU;

public interface ICarService {

    DtoCar saveCar(DtoCarIU dtoCarIU);
}


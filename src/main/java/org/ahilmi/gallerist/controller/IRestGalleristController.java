package org.ahilmi.gallerist.controller;

import org.ahilmi.gallerist.dto.DtoGallerist;
import org.ahilmi.gallerist.dto.DtoGalleristIU;

public interface IRestGalleristController {

    RootEntity<DtoGallerist> saveGallerist(DtoGalleristIU dtoGalleristIU);
}


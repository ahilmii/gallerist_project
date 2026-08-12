package org.ahilmi.gallerist.service;

import org.ahilmi.gallerist.dto.DtoGallerist;
import org.ahilmi.gallerist.dto.DtoGalleristIU;

public interface IGalleristService {

    DtoGallerist saveGallerist(DtoGalleristIU dtoGalleristIU);
}
package org.ahilmi.gallerist.service.impl;

import org.ahilmi.gallerist.dto.DtoAddress;
import org.ahilmi.gallerist.dto.DtoGallerist;
import org.ahilmi.gallerist.dto.DtoGalleristIU;
import org.ahilmi.gallerist.exception.BaseException;
import org.ahilmi.gallerist.exception.ErrorMessage;
import org.ahilmi.gallerist.exception.MessageType;
import org.ahilmi.gallerist.model.Address;
import org.ahilmi.gallerist.model.Gallerist;
import org.ahilmi.gallerist.repository.AddressRepository;
import org.ahilmi.gallerist.repository.GalleristRepository;
import org.ahilmi.gallerist.service.IGalleristService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
public class GalleristServiceImpl implements IGalleristService {

    @Autowired
    private GalleristRepository galleristRepository;

    @Autowired
    private AddressRepository addressRepository;

    private Gallerist createGallerist(DtoGalleristIU dtoGalleristIU) {

        Optional<Address> optAddress = addressRepository.findById(dtoGalleristIU.getAddressId());
        if (optAddress.isEmpty()) {
            throw new BaseException(
                    new ErrorMessage(MessageType.NO_RECORD_EXIST, dtoGalleristIU.getAddressId().toString()));
        }

        Gallerist gallerist = new Gallerist();
        gallerist.setCreateTime(new Date());

        BeanUtils.copyProperties(dtoGalleristIU, gallerist);
        gallerist.setAddress(optAddress.get());

        return gallerist;

    }

    @Override
    public DtoGallerist saveGallerist(DtoGalleristIU dtoGalleristIU) {
        DtoGallerist dtoGallerist = new DtoGallerist();
        DtoAddress dtoAddress = new DtoAddress();

        Gallerist savedGallerist = galleristRepository.save(createGallerist(dtoGalleristIU));

        BeanUtils.copyProperties(savedGallerist, dtoGallerist);
        BeanUtils.copyProperties(savedGallerist.getAddress(), dtoAddress);

        dtoGallerist.setAddress(dtoAddress);
        return dtoGallerist;
    }

}


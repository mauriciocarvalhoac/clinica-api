package com.mrc.clinic.clinic_api.service;

import com.mrc.clinic.clinic_api.entity.dto.CargoDTO;
import com.mrc.clinic.clinic_api.entity.enums.EnumSituacao;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface CargoService {


    @Nullable List<CargoDTO> listAll();

    @Nullable CargoDTO save(CargoDTO dto);

    @Nullable List<CargoDTO> filter(String descricao, EnumSituacao situacao);
}

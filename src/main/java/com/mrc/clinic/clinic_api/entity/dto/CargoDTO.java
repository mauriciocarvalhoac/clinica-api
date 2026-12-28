package com.mrc.clinic.clinic_api.entity.dto;

import com.mrc.clinic.clinic_api.entity.enums.EnumSituacao;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
public class CargoDTO implements Serializable {
    private Long id;
    private String descricao;
    private EnumSituacao situacao;

}

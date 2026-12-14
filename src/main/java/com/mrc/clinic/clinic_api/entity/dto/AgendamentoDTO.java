package com.mrc.clinic.clinic_api.entity.dto;

import com.mrc.clinic.clinic_api.entity.enums.EnumFormaPagamento;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
public class AgendamentoDTO implements Serializable {
    private Long id;
    private PacienteDTO paciente;
    @Enumerated(EnumType.STRING)
    private EnumFormaPagamento formaPagamento;
    private BigDecimal valorConsulta;
    private ConvenioDTO convenio;
    private PlanoDTO plano;
}

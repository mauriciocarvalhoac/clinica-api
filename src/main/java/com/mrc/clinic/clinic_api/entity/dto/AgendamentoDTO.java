package com.mrc.clinic.clinic_api.entity.dto;

import com.mrc.clinic.clinic_api.entity.enums.EnumFormaPagamento;
import com.mrc.clinic.clinic_api.entity.enums.EnumModoAtendimento;
import com.mrc.clinic.clinic_api.entity.enums.EnumTipoAtendimento;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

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
    private EspecialidadeDTO especialidade;
    private AgendaDTO agenda;
    private MedicoDTO medico;

    private LocalDate dataAtendimento;
    private LocalTime horaAtendimentoIni;
    private EnumModoAtendimento modoAtendimento;
    private EnumTipoAtendimento tipoAtendimento;

    private String observacao;

}

package com.mrc.clinic.clinic_api.entity.dto;

import com.mrc.clinic.clinic_api.entity.enums.EnumFormaPagamento;
import com.mrc.clinic.clinic_api.entity.enums.EnumModoAtendimento;
import com.mrc.clinic.clinic_api.entity.enums.EnumSituacaoAgendamento;
import com.mrc.clinic.clinic_api.entity.enums.EnumTipoAtendimento;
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
    private BigDecimal valorConsulta;
    private LocalDate dataAtendimento;
    private LocalTime horaAtendimentoIni;
    private LocalTime horaAtendimentoFim;

    private EnumFormaPagamento formaPagamento;
    private EnumSituacaoAgendamento situacaoAgendamento;
    private EnumModoAtendimento modoAtendimento;
    private EnumTipoAtendimento tipoAtendimento;

    private ConvenioDTO convenio;
    private PlanoDTO plano;
    private EspecialidadeDTO especialidade;
    private AgendaDTO agenda;
    private MedicoDTO medico;


    private String observacao;

}

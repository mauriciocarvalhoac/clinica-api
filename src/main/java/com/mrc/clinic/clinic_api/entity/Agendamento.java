package com.mrc.clinic.clinic_api.entity;

import com.mrc.clinic.clinic_api.entity.enums.EnumFormaPagamento;
import com.mrc.clinic.clinic_api.entity.enums.EnumModoAtendimento;
import com.mrc.clinic.clinic_api.entity.enums.EnumSituacaoAgendamento;
import com.mrc.clinic.clinic_api.entity.enums.EnumTipoAtendimento;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Temporal;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tb_agendamento")
public class Agendamento implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private BigDecimal valorConsulta;
    @Temporal
    private LocalDate dataAtendimento;
    @Temporal
    private LocalTime horaAtendimentoIni;
    @Temporal
    private LocalTime horaAtendimentoFim;
    @Enumerated(EnumType.STRING)
    private EnumSituacaoAgendamento situacaoAgendamento;
    @Enumerated(EnumType.STRING)
    private EnumModoAtendimento modoAtendimento;
    @Enumerated(EnumType.STRING)
    private EnumTipoAtendimento tipoAtendimento;
    @Enumerated(EnumType.STRING)
    private EnumFormaPagamento formaPagamento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "paciente_id")
    private Paciente paciente;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "convenio_id")
    private Convenio convenio;
    @JoinColumn(name = "plano_id")
    @ManyToOne(fetch = FetchType.LAZY)
    private Plano plano;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "especialidade_id")
    private Especialidade especialidade;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "agenda_id")
    private Agenda agenda;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medico_id")
    private Medico medico;

    private String observacao;
}

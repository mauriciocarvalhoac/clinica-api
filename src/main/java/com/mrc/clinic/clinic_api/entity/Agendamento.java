package com.mrc.clinic.clinic_api.entity;

import com.mrc.clinic.clinic_api.entity.enums.EnumFormaPagamento;
import com.mrc.clinic.clinic_api.entity.enums.EnumModoAtendimento;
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
    @Enumerated(EnumType.STRING)
    private EnumFormaPagamento formaPagamento;
    private BigDecimal valorConsulta;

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
    @Temporal
    private LocalDate dataAtendimento;
    @Enumerated(EnumType.STRING)
    private EnumModoAtendimento modoAtendimento;
    @Enumerated(EnumType.STRING)
    private EnumTipoAtendimento tipoAtendimento;
}

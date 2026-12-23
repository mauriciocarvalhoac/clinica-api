package com.mrc.clinic.clinic_api.entity.enums;

public enum EnumSituacaoAgendamento {
    AGENDADO("Agendado"),
    PENDENTE("Pendente"),
    CONFIRMADO("Confirmado"),
    ATENDIDO("Atendido"),
    ;

    private final String descricao;

    EnumSituacaoAgendamento(String descricao) {
        this.descricao = descricao;
    }
}

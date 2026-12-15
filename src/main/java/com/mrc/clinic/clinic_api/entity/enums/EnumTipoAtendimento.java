package com.mrc.clinic.clinic_api.entity.enums;

public enum EnumTipoAtendimento {
    P("Primeiro Atendimento"),
    N("Normal"),
    R("Retorno"),
    ;

    private final String descricao;

    EnumTipoAtendimento(String descricao) {
        this.descricao = descricao;
    }
}

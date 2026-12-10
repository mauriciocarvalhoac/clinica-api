package com.mrc.clinic.clinic_api.entity.enums;

public enum EnumFormaPagamento {
    P("Particular"),
    C("Convênio"),
    ;

    private final String descricao;

    EnumFormaPagamento(String descricao) {
        this.descricao = descricao;
    }
}

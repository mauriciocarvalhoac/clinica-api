package com.mrc.clinic.clinic_api.entity.enums;

public enum EnumModoAtendimento {
    P("Presencial"),
    T("Teleconsulta"),
    ;

    private final String descricao;

    EnumModoAtendimento(String descricao) {
        this.descricao = descricao;
    }
}

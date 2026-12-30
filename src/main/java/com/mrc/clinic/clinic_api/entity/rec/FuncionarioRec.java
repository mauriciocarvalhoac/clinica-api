package com.mrc.clinic.clinic_api.entity.rec;

import com.mrc.clinic.clinic_api.entity.Cargo;

public record FuncionarioRec(
        Long id,
        String nome,
        String cpf,
        String email,
        Cargo cargo) {
}

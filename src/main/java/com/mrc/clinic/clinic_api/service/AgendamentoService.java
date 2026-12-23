package com.mrc.clinic.clinic_api.service;

import com.mrc.clinic.clinic_api.entity.dto.AgendamentoDTO;
import jakarta.validation.Valid;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface AgendamentoService {
    AgendamentoDTO save(@Valid AgendamentoDTO dto);

    @Nullable List<AgendamentoDTO> listAll();
}

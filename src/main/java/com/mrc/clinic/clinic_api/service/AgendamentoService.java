package com.mrc.clinic.clinic_api.service;

import com.mrc.clinic.clinic_api.entity.dto.AgendamentoDTO;
import jakarta.validation.Valid;

public interface AgendamentoService {
    AgendamentoDTO save(@Valid AgendamentoDTO dto);

}

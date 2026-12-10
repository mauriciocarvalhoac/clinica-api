package com.mrc.clinic.clinic_api.service.impl;

import com.mrc.clinic.clinic_api.entity.Agendamento;
import com.mrc.clinic.clinic_api.entity.dto.AgendamentoDTO;
import com.mrc.clinic.clinic_api.repository.AgendamentoRepository;
import com.mrc.clinic.clinic_api.service.AgendamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AgendamentoServiceImpl extends AbstractServiceImpl implements AgendamentoService {

    @Autowired
    private AgendamentoRepository repo;

    @Transactional
    @Override
    public AgendamentoDTO save(AgendamentoDTO dto) {
        Agendamento saved = repo.save(to(dto));
        return to(saved);
    }

}

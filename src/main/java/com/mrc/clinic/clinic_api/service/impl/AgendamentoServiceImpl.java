package com.mrc.clinic.clinic_api.service.impl;

import com.mrc.clinic.clinic_api.entity.Agenda;
import com.mrc.clinic.clinic_api.entity.Agendamento;
import com.mrc.clinic.clinic_api.entity.dto.AgendamentoDTO;
import com.mrc.clinic.clinic_api.exceptionConfig.exceptions.ObjectNotFoundException;
import com.mrc.clinic.clinic_api.repository.AgendaRepository;
import com.mrc.clinic.clinic_api.repository.AgendamentoRepository;
import com.mrc.clinic.clinic_api.service.AgendamentoService;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AgendamentoServiceImpl extends AbstractServiceImpl implements AgendamentoService {

    @Autowired
    private AgendamentoRepository repo;
    @Autowired
    private AgendaRepository repoAgenda;

    @Transactional
    @Override
    public AgendamentoDTO save(AgendamentoDTO dto) {
        Agenda agenda = repoAgenda.findById(dto.getAgenda().getId()).orElseThrow(() -> new ObjectNotFoundException("Agenda não encontrada"));

        Agendamento entity = to(dto);
        entity.setHoraAtendimentoFim(entity.getHoraAtendimentoIni().plusMinutes(agenda.getDuracao().getMinute()));
        entity.setMedico(agenda.getFuncionario().getMedico());
        Agendamento saved = repo.save(entity);
        return to(saved);
    }

    @Override
    public @Nullable List<AgendamentoDTO> listAll() {
        return repo.findAll().stream().map(this::to).toList();
    }


}

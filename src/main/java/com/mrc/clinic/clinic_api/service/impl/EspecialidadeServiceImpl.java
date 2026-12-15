package com.mrc.clinic.clinic_api.service.impl;

import com.mrc.clinic.clinic_api.entity.Especialidade;
import com.mrc.clinic.clinic_api.entity.dto.EspecialidadeDTO;
import com.mrc.clinic.clinic_api.exceptionConfig.exceptions.ObjectNotFoundException;
import com.mrc.clinic.clinic_api.repository.EspecialidadeRepository;
import com.mrc.clinic.clinic_api.service.EspecialidadeService;
import com.mrc.clinic.clinic_api.util.MsgUtil;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EspecialidadeServiceImpl extends AbstractServiceImpl implements EspecialidadeService {

    @Autowired
    private EspecialidadeRepository repository;


    @Override
    public List<EspecialidadeDTO> listAll() {
        return repository.findAll().stream().map(this::to)
                .sorted(Comparator.comparing(EspecialidadeDTO::getDescricao, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    @Override
    public @Nullable EspecialidadeDTO save(EspecialidadeDTO dto) {
        Optional<Especialidade> opt = repository.findByDescricao(dto.getDescricao());
        if (opt.isEmpty()) {
            Especialidade save = repository.save(to(dto));
            return to(save);
        }
        throw new ObjectNotFoundException(MsgUtil.ITEM_EXISTENTE.replace("%s", dto.getDescricao()));
    }

    @Override
    public @Nullable Long delete(Long id) {
        Optional<Especialidade> opt = repository.findById(id);
        if (opt.isPresent()) {
            repository.deleteById(id);
            return id;
        }
        throw new ObjectNotFoundException("Id " + id + " não pode ser excluído.");
    }

    @Override
    public @Nullable EspecialidadeDTO findById(Long id) {
        return repository.findById(id).map(this::to).orElseThrow(() -> new ObjectNotFoundException("Especialidade não encontrado."));
    }

    @Override
    public @Nullable EspecialidadeDTO update(Long id, EspecialidadeDTO dto) {
        Optional<Especialidade> opt = repository.findById(id);
        if (opt.isPresent()) {
            Optional<Especialidade> descricao = repository.findByDescricao(dto.getDescricao());
            if (descricao.isPresent() && !id.equals(descricao.get().getId())) {
                throw new ObjectNotFoundException(MsgUtil.ITEM_EXISTENTE.replace("%s", dto.getDescricao()));
            }
            dto.setId(id);
            Especialidade save = repository.save(to(dto));
            return to(save);
        }
        throw new ObjectNotFoundException("Id " + id + " não existe.");
    }

    @Override
    public List<EspecialidadeDTO> filterBy(String descricao, String situacao) {
        Especialidade obj = new Especialidade();
        obj.setDescricao(descricao);
//        obj.setSituacao((situacao != null && situacao != "null") ? Boolean.valueOf(situacao) : null);

        ExampleMatcher matcher = ExampleMatcher
                .matchingAll()
                .withIgnoreCase()
                .withIgnoreNullValues()
                .withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING);

        Example<Especialidade> example = Example.of(obj, matcher);
        return repository.findAll(example).stream().map(this::to).collect(Collectors.toList());
    }

    @Override
    public List<EspecialidadeDTO> listAllAtivas() {
        return repository.listAllAtivas().stream()
                .map(this::to).collect(Collectors.toList());
    }

    @Override
    public @Nullable EspecialidadeDTO buscarEspecialidadeAndMedicos(Long id) {
        return repository.buscarEspecialidadeAndMedicos(id)
                .map(this::to).orElseThrow(() -> new ObjectNotFoundException("Não existe especialidade com medicos cadastrados."));
    }

}

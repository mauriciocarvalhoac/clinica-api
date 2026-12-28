package com.mrc.clinic.clinic_api.service.impl;

import com.mrc.clinic.clinic_api.entity.Cargo;
import com.mrc.clinic.clinic_api.entity.dto.CargoDTO;
import com.mrc.clinic.clinic_api.entity.enums.EnumSituacao;
import com.mrc.clinic.clinic_api.repository.CargoRepository;
import com.mrc.clinic.clinic_api.service.CargoService;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CargoServiceImpl extends AbstractServiceImpl implements CargoService {
    @Autowired
    private CargoRepository repository;

    @Override
    public @Nullable List<CargoDTO> listAll() {
        return repository.findAll().stream().map(this::to).toList();
    }

    @Override
    public @Nullable CargoDTO save(CargoDTO dto) {
        return to(repository.save(to(dto)));
    }

    @Override
    public @Nullable List<CargoDTO> filter(String descricao, EnumSituacao situacao) {
        Cargo object = new Cargo();
        object.setDescricao(descricao);
        object.setSituacao(situacao);

        ExampleMatcher exampleMatcher = ExampleMatcher
                .matchingAll()
                .withIgnoreCase()
                .withIgnoreNullValues()
                .withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING);

        Example example = Example.of(object, exampleMatcher);
        return repository.findAll(example);
    }

}
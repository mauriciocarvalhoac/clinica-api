package com.mrc.clinic.clinic_api.service.impl;

import com.mrc.clinic.clinic_api.entity.EnumCargo;
import com.mrc.clinic.clinic_api.entity.Funcionario;
import com.mrc.clinic.clinic_api.entity.MedicoEspecialidade;
import com.mrc.clinic.clinic_api.entity.Usuario;
import com.mrc.clinic.clinic_api.entity.dto.*;
import com.mrc.clinic.clinic_api.exceptionConfig.exceptions.ObjectExistingException;
import com.mrc.clinic.clinic_api.exceptionConfig.exceptions.ObjectNotFoundException;
import com.mrc.clinic.clinic_api.repository.FuncionarioRepository;
import com.mrc.clinic.clinic_api.service.FuncionarioService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FuncionarioServiceImpl extends AbstractServiceImpl implements FuncionarioService {
    @Autowired
    private FuncionarioRepository repository;

    @Override
    @Transactional
    public FuncionarioDTO save(FuncionarioDTO dto) {
        Optional<Funcionario> opt = repository.findByCpf(dto.getCpf());
        if (opt.isPresent()) {
            throw new ObjectExistingException("Esse CPF já existe.");
        }
        Funcionario saved = repository.save(to(dto));
        return to(saved);
    }

    @Override
    public List<FuncionarioDTO> listAll() {
        return repository.list().stream()
                .map(this::to)
                .sorted(Comparator.comparing(FuncionarioDTO::getNome))
                .collect(Collectors.toList());
    }

    @Override
    public List<FuncionarioDTO> listMedicos() {
        return repository.listMedicosAndEspecialidades(EnumCargo.MED).stream().map(this::toListMedicosAndEspecialidades).toList();
    }

    private FuncionarioDTO toListMedicosAndEspecialidades(Funcionario funcionario) {
        FuncionarioDTO dto = new FuncionarioDTO();
        dto.setId(funcionario.getId());
        dto.setNome(funcionario.getNome());

        if (funcionario.getMedico() != null) {
            MedicoDTO medicoDTO = new MedicoDTO();
            medicoDTO.setId(funcionario.getMedico().getId());
            dto.setMedico(medicoDTO);

            List<MedicoEspecialidadeDTO> mespDTO = new ArrayList<>();
            for (MedicoEspecialidade mesp : funcionario.getMedico().getMedicoEspecialidades()) {
                MedicoEspecialidadeDTO mespDTO1 = new MedicoEspecialidadeDTO();
                mespDTO1.setId(mesp.getId());

                if (mesp.getEspecialidade() != null) {
                    EspecialidadeDTO especialidadeDTO = new EspecialidadeDTO();
                    especialidadeDTO.setId(mesp.getEspecialidade().getId());
                    especialidadeDTO.setDescricao(mesp.getEspecialidade().getDescricao());
                    mespDTO1.setEspecialidade(especialidadeDTO);
                }

                mespDTO.add(mespDTO1);
            }
            dto.getMedico().setMedicoEspecialidades(mespDTO);
        }
        jsonFormatado(dto);
        return dto;
    }

    @Override
    public FuncionarioDTO findById(Long id) {
        return repository.findById(id)
                .map(this::to)
                .orElseThrow(() -> new ObjectNotFoundException("Médico não encontrado."));
    }

    @Override
    @Transactional
    public FuncionarioDTO update(Long id, FuncionarioDTO dto) {
        Funcionario obj = repository.findById(id).orElseThrow(() -> new ObjectNotFoundException("Id " + id + " não encontrado."));

        Optional<Funcionario> optCpf = repository.findByCpf(dto.getCpf());
        if (optCpf.isPresent() && !id.equals(optCpf.get().getId())) {
            throw new ObjectExistingException("CPF já existe na base de dados.");
        }

        dto.setId(id);
        to(dto, obj);
        repository.save(obj);

        return to(obj);
    }


    @Override
    public Long delete(Long id) {
        Optional<Funcionario> opt = repository.findById(id);
        if (opt.isPresent()) {
            repository.deleteById(id);
            return id;
        }
        throw new ObjectNotFoundException("Id " + id + " não pode ser excluído.");
    }

    @Override
    public List<FuncionarioDTO> filterBy(String nome, String cpf) {
        Funcionario obj = new Funcionario();
        obj.setNome(nome);
        obj.setCpf(cpf);

        ExampleMatcher matcher = ExampleMatcher
                .matchingAll()
                .withIgnoreCase()
                .withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING);

        Example<Funcionario> example = Example.of(obj, matcher);

        return repository.findAll(example).stream().map(this::to).collect(Collectors.toList());
    }

    @Override
    public FuncionarioDTO findUsuarioByFuncionarioId(Long id) {
        return repository.findUsuarioByFuncionarioId(id).map(this::funcionarioWithUser)
                .orElseThrow(() -> new ObjectNotFoundException("Esse funcionário não tem um usuário cadastrado."));
    }

    @Override
    public FuncionarioDTO buscarEspecialidadeByMedico(Long id) {
        Funcionario funcionario = repository.buscarEspecialidadeByMedico(id).orElse(new Funcionario());
        return to(funcionario);
    }

    private FuncionarioDTO funcionarioWithUser(Funcionario obj) {
        FuncionarioDTO dto = new FuncionarioDTO();
        dto.setId(obj.getId());
        dto.setNome(obj.getNome());
        dto.setCpf(obj.getCpf());
        dto.setEmailCorporativo(obj.getEmailCorporativo());

        if (obj.getDepartamento() != null) {
            DepartamentoDTO departamento = new DepartamentoDTO();
            BeanUtils.copyProperties(obj.getDepartamento(), departamento);
            dto.setDepartamento(departamento);
        }

        dto.setMatricula(obj.getMatricula());
        dto.setDataAdmissao(obj.getDataAdmissao());

        obj.setUsuario(obj.getUsuario() == null ? new Usuario() : obj.getUsuario());

        UsuarioDTO dtoUser = new UsuarioDTO();
        dtoUser.setId(obj.getUsuario().getId());
        dtoUser.setUsername(obj.getUsuario().getUsername());
        dtoUser.setSituacao(obj.getUsuario().getSituacao());
        dtoUser.setRole(obj.getUsuario().getRole());
        dto.setUsuario(dtoUser);

        return dto;
    }


}

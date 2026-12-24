package com.mrc.clinic.clinic_api.entity.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.mrc.clinic.clinic_api.entity.Departamento;
import com.mrc.clinic.clinic_api.entity.EnumCargo;
import jakarta.persistence.Embedded;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Temporal;

import java.time.LocalDate;

@Getter
@Setter
public class FuncionarioDTO {
    private Long id;
    @NotNull(message = "O campo Nome é obrigatório.")
    @Size(max = 250, message = "O valor maximo do campo Nome é 250 caracteres.")
    private String nome;
    @NotNull(message = "O campo CPF é obrigatório.")
    @Size(max = 11, message = "O valor maximo do campo CPF é 11 caracteres.")
    private String cpf;
    @Email(message = "O campo Email está inválido")
    @Size(max = 100, message = "O valor maximo do campo Email é 100 caracteres.")
    @NotNull(message = "O campo Email é obrigatório.")
    private String email;
    @Email(message = "O campo Email está inválido")
    @Size(max = 100, message = "O valor maximo do campo Email é 100 caracteres.")
    @NotNull(message = "O campo Email é obrigatório.")
    private String emailCorporativo;

    @NotNull(message = "O campo Celular é obrigatório.")
    @Size(max = 15, message = "O valor maximo do campo Celular é 15 caracteres.")
    private String celular;
    @Size(max = 15, message = "O valor maximo do campo Telefone é 15 caracteres.")
    private String telefone;
    @Temporal
    @NotNull(message = "O campo Data de Nascimento é obrigatório.")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate dataNascimento;
    @Size(max = 15, message = "O valor maximo do campo RG é 15 caracteres.")
    private String rg;
    @Size(max = 1, message = "O valor maximo do campo Gênero é 1 caracteres.")
    private String genero;
    private String paisOrigem;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "O campo Função é obrigatório.")
    private EnumCargo funcao;
    private Departamento departamento;
    @Size(max = 20, message = "O valor maximo do campo Matrícula é 20 caracteres.")
    private String matricula;
    @Temporal
    @NotNull(message = "O campo Data de Admissão é obrigatória.")
    private LocalDate dataAdmissao;

    @Embedded
    @JsonIgnore
    private EnderecoDTO endereco = new EnderecoDTO();
    private UsuarioDTO usuario;
    private MedicoDTO medico;

}

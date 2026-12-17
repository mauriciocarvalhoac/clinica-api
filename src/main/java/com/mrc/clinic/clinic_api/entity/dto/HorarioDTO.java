package com.mrc.clinic.clinic_api.entity.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class HorarioDTO {
    @JsonFormat(pattern = "HH:mm")
    private LocalTime hora;
    private Boolean disponivel;
}

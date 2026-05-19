package com.farabello.spring_boot_essentials.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class ExercicioDto {


    @NotBlank // NULA, VAZIA
    private String nome;

    @NotBlank
    private String grupoMuscular;

}

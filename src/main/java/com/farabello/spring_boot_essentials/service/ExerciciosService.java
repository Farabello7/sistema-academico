package com.farabello.spring_boot_essentials.service;

import com.farabello.spring_boot_essentials.database.model.ExerciciosEntity;
import com.farabello.spring_boot_essentials.database.repository.IExerciciosRepository;
import com.farabello.spring_boot_essentials.dto.ExercicioDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExerciciosService {

    private final IExerciciosRepository exerciciosRepository;

    public List<ExerciciosEntity> findAll() {
        return exerciciosRepository.findAll();
    }

    public void save (ExercicioDto exercicioDto) {
        ExerciciosEntity exercicios = ExerciciosEntity.builder()
                .nome(exercicioDto.getNome())
                .grupoMuscular(exercicioDto.getGrupoMuscular())
                .build();

        exerciciosRepository.save(exercicios);
    }

    public List<ExerciciosEntity> getExerciciosByGrupoMuscular(String grupoMuscular) {
        return exerciciosRepository.findAllByGrupoMuscular(grupoMuscular);
    }


}

package com.farabello.spring_boot_essentials.service;

import com.farabello.spring_boot_essentials.database.model.AlunosEntity;
import com.farabello.spring_boot_essentials.database.model.ExerciciosEntity;
import com.farabello.spring_boot_essentials.database.model.TreinosEntity;
import com.farabello.spring_boot_essentials.database.repository.IAlunosRepository;
import com.farabello.spring_boot_essentials.database.repository.IExerciciosRepository;
import com.farabello.spring_boot_essentials.database.repository.ITreinosRepository;
import com.farabello.spring_boot_essentials.dto.TreinoDto;
import com.farabello.spring_boot_essentials.exception.BadRequestException;
import com.farabello.spring_boot_essentials.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class TreinoService {

    private final IAlunosRepository alunosRepository;
    private final IExerciciosRepository exerciciosRepository;
    private final ITreinosRepository treinosRepository;

    public void criarTreino(TreinoDto treinoDto) throws NotFoundException, BadRequestException {
        Set<ExerciciosEntity> exercicios = new HashSet<>();

        AlunosEntity aluno = alunosRepository.findById(treinoDto.getAlunoId())
                .orElseThrow(() -> new NotFoundException("Aluno nao encontrado"));

        TreinosEntity treino = treinosRepository.findByNomeAndAlunoId(treinoDto.getNome(), treinoDto.getAlunoId())
                .orElse(null);

        if(treino != null){
            throw new BadRequestException("Ja existe um treino com esse nome para este aluno");
        }

        for(Integer  exercicioId : treinoDto.getExerciciosIds()) {
            ExerciciosEntity exercicio = exerciciosRepository.findById(exercicioId)
                    .orElseThrow(() -> new NotFoundException(String.format("Exercicio %s nao encontrado", exercicioId)));

            exercicios.add(exercicio);
        }

        treino = TreinosEntity.builder()
                .nome(treinoDto.getNome())
                .aluno(aluno)
                .exercicios(exercicios)
                .build();

            treinosRepository.save(treino);
    }
}

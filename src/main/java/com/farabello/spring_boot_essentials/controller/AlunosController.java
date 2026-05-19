package com.farabello.spring_boot_essentials.controller;

import com.farabello.spring_boot_essentials.database.model.AvaliacoesFisicasEntity;
import com.farabello.spring_boot_essentials.database.model.ExerciciosEntity;
import com.farabello.spring_boot_essentials.dto.AlunoDto;
import com.farabello.spring_boot_essentials.dto.ExercicioDto;
import com.farabello.spring_boot_essentials.exception.BadRequestException;
import com.farabello.spring_boot_essentials.exception.NotFoundException;
import com.farabello.spring_boot_essentials.service.AlunosService;
import com.farabello.spring_boot_essentials.service.ExerciciosService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/v1/alunos")
@RequiredArgsConstructor
public class AlunosController {

    private final AlunosService alunosService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void criarAluno(@Valid @RequestBody AlunoDto alunoDto) throws BadRequestException {
        alunosService.criarAluno(alunoDto);
    }

    @GetMapping("/{AlunoId}/avaliacao")
    @ResponseStatus(HttpStatus.OK)
    public AvaliacoesFisicasEntity getAvaliacaoFisica(@PathVariable Integer AlunoId) throws NotFoundException {
        return alunosService.getAlunoAvaliacao(AlunoId);
    }

    @DeleteMapping("/{AlunoId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removerAluno(@PathVariable Integer AlunoId) throws Exception {
        alunosService.deletarAluno(AlunoId);
    }


}


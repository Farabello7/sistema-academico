package com.farabello.spring_boot_essentials.service;

import com.farabello.spring_boot_essentials.database.model.AlunosEntity;
import com.farabello.spring_boot_essentials.database.model.AvaliacoesFisicasEntity;
import com.farabello.spring_boot_essentials.dto.AvaliacoesFisicasProjection;
import com.farabello.spring_boot_essentials.exception.BadRequestException;
import com.farabello.spring_boot_essentials.exception.NotFoundException;


import com.farabello.spring_boot_essentials.database.repository.IAlunosRepository;
import com.farabello.spring_boot_essentials.database.repository.IAvaliacoesFisicasRepository;
import com.farabello.spring_boot_essentials.dto.AvaliacaoFisicaDto;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AvaliacaoFisicaService {

    private final IAlunosRepository alunosRepository;
    private final IAvaliacoesFisicasRepository avaliacoesRepository;

    public void criarAvaliacaoFisica(AvaliacaoFisicaDto avaliacaoFisicaDto) throws NotFoundException, BadRequestException{
     AlunosEntity aluno = alunosRepository.findById(avaliacaoFisicaDto.getAlunoId())
                .orElseThrow(() -> new NotFoundException("Aluno não encontrado"));

        AvaliacoesFisicasEntity avaliacaoFisica = aluno.getAvaliacoesFisicas();
        if(avaliacaoFisica != null){
            throw new BadRequestException("Avaliacao fisica ja cadastrada para este aluno");
        }

        avaliacaoFisica = AvaliacoesFisicasEntity.builder()
                .peso(avaliacaoFisicaDto.getPeso())
                .altura(avaliacaoFisicaDto.getAltura())
                .porcentagemGorduraCorporal(avaliacaoFisicaDto.getPercentualGorduraCorporal())
                .build();


        avaliacaoFisica = avaliacoesRepository.save(avaliacaoFisica);

        aluno.setAvaliacoesFisicas(avaliacaoFisica);
        alunosRepository.save(aluno);

    }



    public List<AvaliacoesFisicasProjection> getAllAvaliacoes() {
        return avaliacoesRepository.getAllAvaliacoes();

    }

    public Page<AvaliacoesFisicasProjection> getAllAvaliacoesPageable(Integer page, Integer size) {
        return avaliacoesRepository.getAllAvaliacoesPage(PageRequest.of(page,size));
    }


}

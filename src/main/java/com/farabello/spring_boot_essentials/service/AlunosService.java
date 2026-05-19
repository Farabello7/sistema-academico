package com.farabello.spring_boot_essentials.service;

import com.farabello.spring_boot_essentials.database.model.AlunosEntity;
import com.farabello.spring_boot_essentials.database.model.AvaliacoesFisicasEntity;
import com.farabello.spring_boot_essentials.database.model.TreinosEntity;
import com.farabello.spring_boot_essentials.database.repository.IAlunosRepository;
import com.farabello.spring_boot_essentials.database.repository.IAvaliacoesFisicasRepository;
import com.farabello.spring_boot_essentials.database.repository.ITreinosRepository;
import com.farabello.spring_boot_essentials.dto.AlunoDto;
import com.farabello.spring_boot_essentials.exception.BadRequestException;
import com.farabello.spring_boot_essentials.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlunosService {

    private final IAvaliacoesFisicasRepository avaliacoesFisicasRepository;
    private final ITreinosRepository treinosRepository;
    private final IAlunosRepository alunosRepository;

    public void criarAluno(AlunoDto alunoDto) throws BadRequestException {
        AlunosEntity aluno = alunosRepository.findByEmail(alunoDto.getEmail())
                .orElse(null);

        if (aluno != null) {
            throw new BadRequestException("Aluno ja cadastrado");
        }

        alunosRepository.save(AlunosEntity.builder()
                .nome(alunoDto.getNome())
                .email(alunoDto.getEmail())
                .build());
    }

    public AvaliacoesFisicasEntity getAlunoAvaliacao(Integer AlunoId) throws NotFoundException {
        AlunosEntity alunos = alunosRepository.findByIdFetch(AlunoId)
                .orElseThrow(() -> new NotFoundException("Aluno nao encontrado"));

        AvaliacoesFisicasEntity avaliacao = alunos.getAvaliacoesFisicas();
        if(avaliacao == null){
            throw new NotFoundException("Avaliaçao fisica nao encontrada para este aluno");

        }
        return avaliacao;
    }

    @Transactional
    public void deletarAluno(Integer alunoId) throws Exception {
        AlunosEntity alunos = alunosRepository.findByIdFetch(alunoId)
                .orElseThrow(() -> new NotFoundException("Aluno nao encontrado"));

        //1. deletar treinos do aluno
        List<Integer> treinosAlunoIds = alunos.getTreinos().stream()
                .map(TreinosEntity::getId)
                        .toList();

        treinosRepository.deleteAllById(treinosAlunoIds);

        //2. deletar o aluno
        alunosRepository.deleteById(alunoId);

        if(1 == 1){
            throw new Exception("Erro inesperado");
        }




        //3. deletar avaliacao fisica
        //ERRO INESPERADO
        //transacao rollback
        avaliacoesFisicasRepository.deleteById(alunos.getAvaliacoesFisicas().getId());

        alunosRepository.deleteById(alunoId);
    }

}


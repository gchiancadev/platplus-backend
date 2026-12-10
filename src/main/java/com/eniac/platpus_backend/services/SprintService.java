package com.eniac.platpus_backend.services;

import com.eniac.platpus_backend.domain.Projetos;
import com.eniac.platpus_backend.domain.Sprint;
import com.eniac.platpus_backend.dto.ProjetosResponse;
import com.eniac.platpus_backend.dto.SprintRequest;
import com.eniac.platpus_backend.dto.SprintResponse;
import com.eniac.platpus_backend.exception.RecursoNaoEncontradoException;
import com.eniac.platpus_backend.repository.IGrupo;
import com.eniac.platpus_backend.repository.IProjetos;
import com.eniac.platpus_backend.repository.ISprint;
import com.eniac.platpus_backend.repository.IUsuarios;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class SprintService {

    private final IGrupo iGrupo;
    private final IUsuarios iUsuarios;
    private final ISprint iSprint;
    private final IProjetos iProjetos;

    public SprintService(IGrupo iGrupo, IUsuarios iUsuarios, ISprint iSprint, IProjetos iProjetos) {
        this.iGrupo = iGrupo;
        this.iUsuarios = iUsuarios;
        this.iSprint = iSprint;
        this.iProjetos = iProjetos;
    }

    private Projetos buscarProjeto(UUID projetoID) {

        if (projetoID == null) {
            return null;
        }

        return iProjetos.findById(projetoID)
                .orElseThrow(() ->
                        new RecursoNaoEncontradoException(
                                "Projeto não encontrado."
                        )
                );
    }

    private Sprint buscarPorId(UUID sprintId) {

        if (sprintId == null) {
            throw new IllegalArgumentException(
                    "O ID do Sprint é obrigatório."
            );
        }

        return iSprint.findById(sprintId)
                .orElseThrow(() ->
                        new RecursoNaoEncontradoException(
                                "Sprint não encontrado."
                        )
                );
    }

    private SprintResponse cadastrar(SprintRequest request){
    
        
        Sprint sprint = new Sprint();

        sprint.getSprintName();
        sprint.getProjeto();
        sprint.getStatusSprint();
        sprint.getDataCriacao();
        sprint.getDataFim();
        sprint.getAtualizadoEm();
        sprint.getDataInicio();
        
        Sprint sprintAtualizar = iSprint.save(sprint);
        
        return SprintResponse.fromEntity(sprintAtualizar);
    }

    private List<SprintResponse> listarTodos(){

        return iSprint.findAll()
                .stream()
                .map(SprintResponse::fromEntity)
                .toList();
    }

    @Transactional
    public List<SprintResponse> listarPorProjeto(UUID projetoID) {

        buscarProjeto(projetoID);

        return iSprint.findByProjetoIdOrderByNumeroAsc(projetoID)
                .stream()
                .map(SprintResponse::fromEntity)
                .toList();
    }

    public List<SprintResponse> atualizar(UUID sprintId) {

    }
        @Transactional
    private void exclur(UUID uuid){
        iSprint.deleteById(uuid);
    }

}

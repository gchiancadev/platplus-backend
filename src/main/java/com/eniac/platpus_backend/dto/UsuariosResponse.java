package com.eniac.platpus_backend.dto;

import com.eniac.platpus_backend.domain.Setor;
import com.eniac.platpus_backend.domain.Usuarios;
import com.eniac.platpus_backend.domain.enums.Perfil;
import com.eniac.platpus_backend.domain.enums.StatusCadastro;

import java.util.UUID;

public record UsuariosResponse(

        UUID id,
        String ra,
        String nome,
        String email,
        String telefone,
        Perfil perfil,
        Setor setor,
        StatusCadastro statusCadastro,
        Usuarios cadastradoPor
) {
    public static UsuariosResponse fromEntity(Usuarios usuarios) {

        return new UsuariosResponse(
                usuarios.getId(),
                usuarios.getRa(),
                usuarios.getNome(),
                usuarios.getEmail(),
                usuarios.getTelefone(),
                usuarios.getPerfil(),
                usuarios.getSetor(),
                usuarios.getStatusCadastro(),
                usuarios.getCadastradoPor()
        );
    }
}

package com.eniac.platpus_backend.services;

import com.eniac.platpus_backend.domain.Usuarios;
import com.eniac.platpus_backend.dto.UsuariosRequeste;
import com.eniac.platpus_backend.dto.UsuariosResponse;
import com.eniac.platpus_backend.repository.IUsuarios;
import jakarta.transaction.Transactional;

public class UsuarioService {

    private IUsuarios iUsuarios;

    public UsuarioService(IUsuarios iUsuarios) {
        this.iUsuarios = iUsuarios;
    }

    @Transactional
    public UsuariosResponse cadastrar(UsuariosRequeste usuariosRequeste){
        if (usuariosRequeste.ra() != null && iUsuarios.existsByEmail(usuariosRequeste.email())){
            throw new IllegalArgumentException("Já existe esse usuario");
        }
        Usuarios usuarios = usuariosRequeste.toEntity();
        Usuarios usuariosSalvo = iUsuarios.save(usuarios);
        return  UsuariosResponse.fromEntity(usuariosSalvo);
    }
}

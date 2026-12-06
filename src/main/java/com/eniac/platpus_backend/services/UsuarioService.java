
package com.eniac.platpus_backend.services;

import com.eniac.platpus_backend.domain.Usuarios;
import com.eniac.platpus_backend.dto.UsuariosRequest;
import com.eniac.platpus_backend.dto.UsuariosResponse;
import com.eniac.platpus_backend.repository.IUsuarios;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final IUsuarios iUsuarios;

    public UsuarioService(IUsuarios iUsuarios) {
        this.iUsuarios = iUsuarios;
    }

    // CADASTRAR USUARIO
    @Transactional
    public UsuariosResponse cadastrar(UsuariosRequest usuariosRequest) {

        if (iUsuarios.existsByRa(usuariosRequest.ra())) {
            throw new IllegalArgumentException(
                    "Já existe um usuário cadastrado com esse RA."
            );
        }

        if (iUsuarios.existsByEmail(usuariosRequest.email())) {
            throw new IllegalArgumentException(
                    "Já existe um usuário cadastrado com esse email."
            );
        }

        Usuarios usuarios = usuariosRequest.toEntity();

        Usuarios usuariosSalvo = iUsuarios.save(usuarios);

        return UsuariosResponse.fromEntity(usuariosSalvo);
    }

    // LISTAR TODOS
    public List<UsuariosResponse> listarTodos() {

        return iUsuarios.findAll()
                .stream()
                .map(UsuariosResponse::fromEntity)
                .toList();
    }

    // BUSCAR POR RA
    public UsuariosResponse buscarPorRA(String ra) {

        Usuarios usuarios = iUsuarios.findByRa(ra)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Usuário não encontrado."
                ));

        return UsuariosResponse.fromEntity(usuarios);
    }

    // ATUALIZAR USUARIO
    @Transactional
    public UsuariosResponse atualizarUsuarios(
            String ra, UsuariosRequest request) {

        Usuarios usuarios = iUsuarios.findByRa(ra)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Usuário não encontrado."
                ));

        if (!usuarios.getEmail().equals(request.email())
                && iUsuarios.existsByEmail(request.email())) {
            throw new IllegalArgumentException(
                    "Esse email já está cadastrado."
            );
        }

        request.preencher(usuarios);

        Usuarios usuariosAtualizado = iUsuarios.save(usuarios);

        return UsuariosResponse.fromEntity(usuariosAtualizado);
    }

    // EXCLUIR USUARIO
    @Transactional
    public void deleteUsuarios(String ra) {

        Usuarios usuarios = iUsuarios.findByRa(ra)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Usuário não encontrado."
                ));

        iUsuarios.delete(usuarios);
    }
}

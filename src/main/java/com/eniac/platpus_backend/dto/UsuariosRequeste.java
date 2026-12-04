package com.eniac.platpus_backend.dto;

import com.eniac.platpus_backend.domain.Setor;
import com.eniac.platpus_backend.domain.Usuarios;
import com.eniac.platpus_backend.domain.enums.Perfil;
import com.eniac.platpus_backend.domain.enums.StatusCadastro;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record UsuariosRequeste(

        @NotBlank
        @Size(max =150, message = "")
        String ra,

        @NotBlank
        @Size(max =150, message = "")
        String nome,

        @Email
        @NotBlank
        @Size(max =150, message = "O email deve ter no maximo 150 caracteres")
        String email,

        @NotBlank
        @Size(max =150, message = " O telefone deve ter no maximo 30 caractere")
        String telefone,

        @NotBlank
        @Size(max =150, message = "")
        Perfil perfil,

        @NotBlank
        @Size(max =150, message = "")
        Setor setor,

        @NotBlank
        StatusCadastro statusCadastro,

        @NotBlank
        Usuarios cadastradoPor
) {
    public Usuarios toEntity(){
        Usuarios usuarios = new Usuarios();
        preencher(usuarios);
        return usuarios;
    }

     public void preencher(Usuarios usuarios){
        usuarios.setRa(ra);
        usuarios.setNome(nome);
        usuarios.setEmail(email);
        usuarios.setTelefone(telefone);
        usuarios.setPerfil(perfil);
        usuarios.setSetor(setor);
        usuarios.setStatusCadastro(statusCadastro);
        usuarios.setCadastradoPor(cadastradoPor);
     }
}

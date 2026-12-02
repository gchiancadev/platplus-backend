    package com.eniac.platpus_backend.domain.entity;

    import com.eniac.platpus_backend.domain.enums.Perfil;
    import com.eniac.platpus_backend.domain.enums.Setor;
    import com.eniac.platpus_backend.domain.enums.StatusCadastro;
    import jakarta.persistence.*;
    import lombok.Getter;
    import lombok.Setter;

    import java.util.UUID;


    @Entity
    @Table(name = "usuarios")
    @Getter
    @Setter
    public class Usuarios {
    
        @Id
        @GeneratedValue(strategy = GenerationType.UUID)
        private UUID id;

        @Column(name = "auth_user_id", unique = true)
        private UUID authUserId;
    
        @Column(nullable = false, unique = true, length = 20)
        private String ra;
    
        @Column(nullable = false, length = 150)
        private String nome;
    
        @Column(nullable = false, unique = true, length = 150)
        private String email;

        @Column(length = 20)
        private String telefone;
    
        @Enumerated(EnumType.STRING)
        @Column(length = 50, nullable = false)
        private Perfil perfil;
    
        @Enumerated(EnumType.STRING)
        @Column(length = 50)
        private Setor setor;

        @Enumerated(EnumType.STRING)
        @Column(name = "status_cadastro", nullable = false, length = 20)
        private StatusCadastro statusCadastro = StatusCadastro.PENDENTE;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "cadastrado_por_id")
        private Usuarios cadastradoPor;
    
        @PrePersist
        @PreUpdate
        private void validarDados() {
            if (perfil == Perfil.ESTAGIARIO && setor == null) {
                throw new IllegalArgumentException("Estagiários devem possuir um setor.");
            }
            if (perfil == null){
                throw new IllegalArgumentException("O perfil deve ser informado.");
            }
        }
    }

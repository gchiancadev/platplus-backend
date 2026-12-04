package com.eniac.platpus_backend.repository;

import com.eniac.platpus_backend.domain.Usuarios;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface IUsuarios extends JpaRepository<Usuarios, UUID> {
    boolean existsByEmail(String email);
}

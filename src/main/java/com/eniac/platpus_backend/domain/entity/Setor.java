package com.eniac.platpus_backend.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "modalidades")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Setor {

    public class Modalidade {

        @Id
        @GeneratedValue(strategy = GenerationType.UUID)
        private Long id;

        private String nome;

        private Setor setor;
    }
}

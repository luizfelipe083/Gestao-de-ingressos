package com.clinica.ingressos.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "locais")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Local {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private Integer capacidadMaxima;
    private String cidade;
}
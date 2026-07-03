package com.clinica.ingressos.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioFormDTO(
        @NotBlank @Size(min = 3, max = 150) String nome,
        @NotBlank @Email String email,
        @NotBlank @Size(min = 6) String senha,
        @NotBlank String logradouro,
        @NotBlank String numero,
        @NotBlank String bairro,
        @NotBlank String cidade,
        @NotBlank @Size(min = 2, max = 2) String estado,
        @NotBlank String cep
) {}
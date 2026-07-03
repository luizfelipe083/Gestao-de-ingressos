package com.clinica.ingressos.dtos;

import jakarta.validation.constraints.NotNull;

public record IngressoFormDTO(
        @NotNull Long usuarioId,
        @NotNull Long eventoId
) {}
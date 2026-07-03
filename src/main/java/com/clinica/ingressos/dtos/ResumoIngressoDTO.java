package com.clinica.ingressos.dtos;

import java.math.BigDecimal;

public record ResumoIngressoDTO(
        long totalIngressosVendidos,
        BigDecimal receitaTotalArrecadada,
        double taxaOcupacaoMedia,
        String eventoMaiorVenda
) {}
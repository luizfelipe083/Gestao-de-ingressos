package com.clinica.ingressos.controllers;

import com.clinica.ingressos.dtos.IngressoFormDTO;
import com.clinica.ingressos.dtos.ResumoIngressoDTO;
import com.clinica.ingressos.models.Ingresso;
import com.clinica.ingressos.services.IngressoService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ingressos")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class IngressoController {

    private final IngressoService ingressoService;

    @PostMapping
    public ResponseEntity<Ingresso> emitir(@RequestBody @Valid IngressoFormDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ingressoService.emitir(dto));
    }

    @GetMapping("/resumo")
    public ResponseEntity<ResumoIngressoDTO> obterResumo() {
        return ResponseEntity.ok(ingressoService.obterResumo());
    }
}
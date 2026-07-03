package com.clinica.ingressos.controllers;

import com.clinica.ingressos.dtos.UsuarioFormDTO;
import com.clinica.ingressos.dtos.UsuarioResponseDTO;
import com.clinica.ingressos.models.Endereco;
import com.clinica.ingressos.models.Usuario;
import com.clinica.ingressos.repositories.UsuarioRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> cadastrar(@RequestBody @Valid UsuarioFormDTO dto) {
        Endereco endereco = new Endereco(null, dto.logradouro(), dto.numero(), dto.bairro(), dto.cidade(), dto.estado(), dto.cep());
        Usuario usuario = new Usuario(null, dto.nome(), dto.email(), passwordEncoder.encode(dto.senha()), endereco);

        Usuario salvo = usuarioRepository.save(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(new UsuarioResponseDTO(salvo.getId(), salvo.getNome(), salvo.getEmail()));
    }
}
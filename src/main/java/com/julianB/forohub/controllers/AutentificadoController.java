package com.julianB.forohub.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.julianB.forohub.securities.DatoTokenJWT;
import com.julianB.forohub.securities.TokenService;
import com.julianB.forohub.models.Usuario;
import com.julianB.forohub.models.dto.UsuarioDTO;

@RestController
@RequestMapping("/login")
@RequiredArgsConstructor
public class AutentificadoController {

    private final TokenService service;

    private final AuthenticationManager manager;

    @PostMapping
    public ResponseEntity<?> inicarSesion(@Valid @RequestBody UsuarioDTO user) {
        var authenticationToken = new UsernamePasswordAuthenticationToken(user.username(), user.password());
        var autenticacion = manager.authenticate(authenticationToken);
        var tokenJWT = service.generateToken((Usuario) autenticacion.getPrincipal());
        return ResponseEntity.ok(new DatoTokenJWT(tokenJWT));

    }

}

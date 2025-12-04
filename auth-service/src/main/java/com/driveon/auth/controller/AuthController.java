package com.driveon.auth.controller;

import com.driveon.auth.entity.Usuario;
import com.driveon.auth.vo.Credenciais;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody Usuario usuario) {
        return ResponseEntity.ok(Map.of(
            "message", "Usuário registrado com sucesso",
            "token", "fake-jwt-token-" + usuario.getUsername()
        ));
    }
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody Credenciais credenciais) {
        return ResponseEntity.ok(Map.of(
            "message", "Login realizado com sucesso",
            "token", "fake-jwt-token-" + credenciais.getUsername()
        ));
    }
    
    @GetMapping("/validate")
    public ResponseEntity<?> validate(@RequestParam String token) {
        return ResponseEntity.ok(Map.of("valid", true));
    }
}

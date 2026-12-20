package it.unicam.cs.ids.hackhub.rest;

import it.unicam.cs.ids.hackhub.controller.AuthController;
import it.unicam.cs.ids.hackhub.domain.model.Utente;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Boundary REST per UC-V1 (Registrazione) e UC-V2 (Login).
 */
@RestController
@RequestMapping("/api/auth")
public class AuthRestController {

    private final AuthController authController;

    public AuthRestController(AuthController authController) {
        this.authController = authController;
    }

    public record RegistrazioneRequest(String nome, String email, String password) {}
    public record LoginRequest(String email, String password) {}

    @PostMapping("/register")
    public ResponseEntity<Utente> registra(@RequestBody RegistrazioneRequest request) {
        Utente creato = authController.registraUtente(request.nome(), request.email(), request.password());
        return ResponseEntity.ok(creato);
    }

    @PostMapping("/login")
    public ResponseEntity<Utente> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authController.login(request.email(), request.password()));
    }
}

package it.unicam.cs.ids.hackhub.controller;

import it.unicam.cs.ids.hackhub.domain.model.Utente;
import it.unicam.cs.ids.hackhub.repository.UtenteRepository;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.UUID;

/**
 * Controller per la realizzazione del caso d'uso UC-V1: Registrazione Account (e login).
 */
@Service
public class AuthController {

    private final UtenteRepository utenteRepository;

    public AuthController(UtenteRepository utenteRepository) {
        this.utenteRepository = Objects.requireNonNull(utenteRepository);
    }

    public Utente registraUtente(String nome, String email, String password) {
        validaDati(nome, email, password);
        if (utenteRepository.esistePerEmail(email)) {
            throw new IllegalArgumentException("Email già registrata nel sistema.");
        }
        Utente nuovoUtente = new Utente(UUID.randomUUID().toString(), nome, email, password);
        utenteRepository.salva(nuovoUtente);
        return nuovoUtente;
    }

    public Utente login(String email, String password) {
        Utente utente = utenteRepository.trovaPerEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Credenziali non valide."));
        if (!utente.verificaPassword(password)) {
            throw new IllegalArgumentException("Credenziali non valide.");
        }
        return utente;
    }

    public void validaDati(String nome, String email, String password) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Il nome è obbligatorio.");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email non valida.");
        }
        if (password == null || password.length() < 6) {
            throw new IllegalArgumentException("La password deve avere almeno 6 caratteri.");
        }
    }
}

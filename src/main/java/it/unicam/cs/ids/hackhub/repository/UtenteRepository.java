package it.unicam.cs.ids.hackhub.repository;

import it.unicam.cs.ids.hackhub.domain.model.Utente;

import java.util.Optional;

/**
 * Interfaccia Bridge per la persistenza degli Utenti.
 */
public interface UtenteRepository {
    void salva(Utente utente);
    Optional<Utente> trovaPerId(String id);
    Optional<Utente> trovaPerEmail(String email);
    boolean esistePerEmail(String email);
}

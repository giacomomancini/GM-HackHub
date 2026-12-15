package it.unicam.cs.ids.hackhub.repository;

import it.unicam.cs.ids.hackhub.domain.model.Team;
import it.unicam.cs.ids.hackhub.domain.model.Utente;

import java.util.Optional;

/**
 * Interfaccia Bridge per la persistenza dei Team.
 */
public interface TeamRepository {
    void salva(Team team);
    Optional<Team> trovaPerId(String id);
    boolean esisteUtenteInTeam(Utente utente);
    boolean esistePerNome(String nome);
}

package it.unicam.cs.ids.hackhub.repository.jpa;

import it.unicam.cs.ids.hackhub.domain.model.Team;
import it.unicam.cs.ids.hackhub.domain.model.Utente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataTeamJpa extends JpaRepository<Team, String> {
    boolean existsByMembriContaining(Utente utente);
    boolean existsByNomeIgnoreCase(String nome);
}

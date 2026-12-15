package it.unicam.cs.ids.hackhub.repository.jpa;

import it.unicam.cs.ids.hackhub.domain.model.Utente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringDataUtenteJpa extends JpaRepository<Utente, String> {
    Optional<Utente> findByEmailIgnoreCase(String email);
    boolean existsByEmailIgnoreCase(String email);
}

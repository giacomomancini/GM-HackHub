package it.unicam.cs.ids.hackhub.repository.jpa;

import it.unicam.cs.ids.hackhub.domain.model.Hackathon;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface SpringDataHackathonJpa extends JpaRepository<Hackathon, String> {
    List<Hackathon> findByNomeStatoAndScadenzaIscrizioniLessThanEqual(String nomeStato, LocalDateTime now);
}

package it.unicam.cs.ids.hackhub.repository;

import it.unicam.cs.ids.hackhub.domain.model.Hackathon;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Interfaccia Bridge per la persistenza degli Hackathon.
 * Disaccoppia i controller di dominio dal meccanismo concreto di storage (InMemory o JPA/H2).
 */
public interface HackathonRepository {
    void salva(Hackathon hackathon);
    Optional<Hackathon> trovaPerId(String id);
    List<Hackathon> trovaTutti();
    List<Hackathon> trovaInIscrizioneScaduti(LocalDateTime now);
}

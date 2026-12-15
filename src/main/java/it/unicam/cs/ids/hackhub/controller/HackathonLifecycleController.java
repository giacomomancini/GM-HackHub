package it.unicam.cs.ids.hackhub.controller;

import it.unicam.cs.ids.hackhub.domain.model.Hackathon;
import it.unicam.cs.ids.hackhub.domain.state.ConclusoState;
import it.unicam.cs.ids.hackhub.repository.HackathonRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

/**
 * Controller per la realizzazione del caso d'uso UC-AUTO1:
 * Chiusura Iscrizioni e Avvio Hackathon (Attore: Tempo).
 */
@Service
public class HackathonLifecycleController {

    private final HackathonRepository hackathonRepository;

    public HackathonLifecycleController(HackathonRepository hackathonRepository) {
        this.hackathonRepository = Objects.requireNonNull(hackathonRepository);
    }

    /**
     * Eseguito periodicamente dallo Scheduler di Spring (Attore: Tempo).
     */
    @Scheduled(fixedRate = 60000)
    public void controllaScadenze() {
        avviaHackathonScaduti(LocalDateTime.now());
    }

    public void avviaHackathonScaduti(LocalDateTime now) {
        List<Hackathon> scaduti = hackathonRepository.trovaInIscrizioneScaduti(now);
        for (Hackathon h : scaduti) {
            if (!h.getTeamIscritti().isEmpty()) {
                h.avanzaAInCorso();
            } else {
                h.concludi(new ConclusoState());
            }
            hackathonRepository.salva(h);
        }
    }
}

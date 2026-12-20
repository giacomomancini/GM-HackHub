package it.unicam.cs.ids.hackhub.rest;

import it.unicam.cs.ids.hackhub.controller.HackathonLifecycleController;
import it.unicam.cs.ids.hackhub.domain.model.Hackathon;
import it.unicam.cs.ids.hackhub.repository.HackathonRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Boundary REST per consultazione Hackathon e trigger manuale scadenze (UC-AUTO1).
 */
@RestController
@RequestMapping("/api/hackathons")
public class HackathonRestController {

    private final HackathonRepository hackathonRepository;
    private final HackathonLifecycleController lifecycleController;

    public HackathonRestController(HackathonRepository hackathonRepository,
                                   HackathonLifecycleController lifecycleController) {
        this.hackathonRepository = hackathonRepository;
        this.lifecycleController = lifecycleController;
    }

    @GetMapping
    public ResponseEntity<List<Hackathon>> elencoHackathon() {
        return ResponseEntity.ok(hackathonRepository.trovaTutti());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Hackathon> dettaglio(@PathVariable String id) {
        return hackathonRepository.trovaPerId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/check-scadenze")
    public ResponseEntity<String> controllaScadenze() {
        lifecycleController.avviaHackathonScaduti(LocalDateTime.now());
        return ResponseEntity.ok("Controllo scadenze eseguito.");
    }
}

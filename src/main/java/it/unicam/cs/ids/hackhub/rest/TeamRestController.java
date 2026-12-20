package it.unicam.cs.ids.hackhub.rest;

import it.unicam.cs.ids.hackhub.controller.TeamController;
import it.unicam.cs.ids.hackhub.domain.model.Team;
import it.unicam.cs.ids.hackhub.domain.model.Utente;
import it.unicam.cs.ids.hackhub.repository.UtenteRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Boundary REST per UC-U1 (Creazione Team).
 */
@RestController
@RequestMapping("/api/teams")
public class TeamRestController {

    private final TeamController teamController;
    private final UtenteRepository utenteRepository;

    public TeamRestController(TeamController teamController, UtenteRepository utenteRepository) {
        this.teamController = teamController;
        this.utenteRepository = utenteRepository;
    }

    public record CreaTeamRequest(String idUtente, String nomeTeam) {}

    @PostMapping
    public ResponseEntity<Team> creaTeam(@RequestBody CreaTeamRequest request) {
        Utente fondatore = utenteRepository.trovaPerId(request.idUtente())
                .orElseThrow(() -> new IllegalArgumentException("Utente non trovato."));
        return ResponseEntity.ok(teamController.creaTeam(fondatore, request.nomeTeam()));
    }
}

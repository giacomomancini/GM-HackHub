package it.unicam.cs.ids.hackhub.controller;

import it.unicam.cs.ids.hackhub.domain.model.OperazioneNonConsentitaException;
import it.unicam.cs.ids.hackhub.domain.model.Team;
import it.unicam.cs.ids.hackhub.domain.model.Utente;
import it.unicam.cs.ids.hackhub.repository.TeamRepository;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.UUID;

/**
 * Controller per la realizzazione del caso d'uso UC-U1: Creazione Team.
 */
@Service
public class TeamController {

    private final TeamRepository teamRepository;

    public TeamController(TeamRepository teamRepository) {
        this.teamRepository = Objects.requireNonNull(teamRepository);
    }

    public Team creaTeam(Utente fondatore, String nomeTeam) {
        Objects.requireNonNull(fondatore, "L'utente fondatore è obbligatorio.");
        if (teamRepository.esisteUtenteInTeam(fondatore)) {
            throw new OperazioneNonConsentitaException("L'utente appartiene già a un altro team.");
        }
        if (nomeTeam == null || nomeTeam.isBlank()) {
            throw new IllegalArgumentException("Il nome del team è obbligatorio.");
        }
        if (teamRepository.esistePerNome(nomeTeam)) {
            throw new IllegalArgumentException("Esiste già un team con questo nome.");
        }

        Team nuovoTeam = new Team(UUID.randomUUID().toString(), nomeTeam, fondatore);
        teamRepository.salva(nuovoTeam);
        return nuovoTeam;
    }
}

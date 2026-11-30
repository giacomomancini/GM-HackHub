package it.unicam.cs.ids.hackhub.controller;

import it.unicam.cs.ids.hackhub.domain.model.DimensioneTeamNonValidaException;
import it.unicam.cs.ids.hackhub.domain.model.Hackathon;
import it.unicam.cs.ids.hackhub.domain.model.OperazioneNonConsentitaException;
import it.unicam.cs.ids.hackhub.domain.model.Team;

import java.util.Objects;

/**
 * Controller per la realizzazione del caso d'uso UC-T1: Iscrizione Team a Hackathon.
 */
public class RegistrationController {

    public boolean iscriviTeam(Hackathon hackathon, Team team) {
        Objects.requireNonNull(hackathon, "L'hackathon non può essere nullo");
        Objects.requireNonNull(team, "Il team non può essere nullo");

        if (!hackathon.isIscrizioneAperta()) {
            throw new OperazioneNonConsentitaException(
                    "Operazione non consentita: le iscrizioni per l'hackathon '" + hackathon.getNome() + "' sono chiuse."
            );
        }

        int dimensioneTeam = team.getDimensione();
        int dimensioneMax = hackathon.getDimMaxTeam();

        if (dimensioneTeam > dimensioneMax) {
            throw new DimensioneTeamNonValidaException(
                    "Dimensione del team non valida: il team ha " + dimensioneTeam +
                    " membri, ma il massimo consentito per l'hackathon è " + dimensioneMax + "."
            );
        }

        hackathon.iscriviTeam(team);
        return true;
    }
}

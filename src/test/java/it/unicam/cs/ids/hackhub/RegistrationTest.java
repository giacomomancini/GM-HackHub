package it.unicam.cs.ids.hackhub;

import it.unicam.cs.ids.hackhub.controller.RegistrationController;
import it.unicam.cs.ids.hackhub.domain.model.*;
import it.unicam.cs.ids.hackhub.domain.state.InIscrizioneState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RegistrationTest {

    private RegistrationController controller;
    private Hackathon hackathon;
    private Team teamValido;
    private Team teamTroppoGrande;

    @BeforeEach
    void setUp() {
        controller = new RegistrationController();
        Organizzatore org = new Organizzatore("org-1", "Mario Rossi", "mario@unicam.it", "pwd");
        Giudice giudice = new Giudice("giu-1", "Luigi Bianchi", "luigi@unicam.it", "pwd");
        List<Mentore> mentori = List.of(new Mentore("men-1", "Anna Verdi", "anna@unicam.it", "pwd"));

        LocalDateTime ora = LocalDateTime.now();
        // Hackathon con dimensione massima del team = 3
        hackathon = new Hackathon(
                "h-1",
                "HackHub 2026",
                "Regolamento",
                ora.plusDays(2),
                ora.plusDays(4),
                ora.plusDays(6),
                "Camerino",
                1000.0,
                3,
                org,
                giudice,
                mentori,
                new InIscrizioneState()
        );

        Utente u1 = new Utente("u-1", "Alice", "alice@test.it", "pwd");
        Utente u2 = new Utente("u-2", "Bob", "bob@test.it", "pwd");
        teamValido = new Team("t-valido", "Coders Duo", u1);
        teamValido.aggiungiMembro(u2); // 2 membri <= 3

        Utente u3 = new Utente("u-3", "Charlie", "charlie@test.it", "pwd");
        Utente u4 = new Utente("u-4", "David", "david@test.it", "pwd");
        Utente u5 = new Utente("u-5", "Eve", "eve@test.it", "pwd");
        teamTroppoGrande = new Team("t-grande", "Big Group", u1);
        teamTroppoGrande.aggiungiMembro(u2);
        teamTroppoGrande.aggiungiMembro(u3);
        teamTroppoGrande.aggiungiMembro(u4); // 4 membri > 3!
    }

    @Test
    @DisplayName("UC-T1 Ramo Eccezione 1.2: Errore se iscrizioni chiuse o hackathon non IN_ISCRIZIONE")
    void testErroreSeIscrizioniChiuse() {
        // Portiamo l'hackathon in stato IN_CORSO
        hackathon.avanzaAInCorso();

        assertThrows(OperazioneNonConsentitaException.class, () ->
                controller.iscriviTeam(hackathon, teamValido)
        );
        assertEquals(0, hackathon.getTeamIscritti().size());
    }

    @Test
    @DisplayName("UC-T1 Ramo Eccezione: Errore se dimensione team supera dimMaxTeam")
    void testErroreDimensioneTeamSuperata() {
        assertThrows(DimensioneTeamNonValidaException.class, () ->
                controller.iscriviTeam(hackathon, teamTroppoGrande)
        );
        assertEquals(0, hackathon.getTeamIscritti().size());
    }

    @Test
    @DisplayName("UC-T1 Flusso Principale: Iscrizione del team completata con successo")
    void testIscrizioneTeamSuccesso() {
        boolean esito = controller.iscriviTeam(hackathon, teamValido);

        assertTrue(esito);
        assertEquals(1, hackathon.getTeamIscritti().size());
        assertTrue(hackathon.getTeamIscritti().contains(teamValido));
    }
}

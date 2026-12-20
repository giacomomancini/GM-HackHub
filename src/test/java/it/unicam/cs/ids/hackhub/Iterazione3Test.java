package it.unicam.cs.ids.hackhub;

import it.unicam.cs.ids.hackhub.controller.AuthController;
import it.unicam.cs.ids.hackhub.controller.HackathonLifecycleController;
import it.unicam.cs.ids.hackhub.controller.TeamController;
import it.unicam.cs.ids.hackhub.domain.model.*;
import it.unicam.cs.ids.hackhub.domain.state.InIscrizioneState;
import it.unicam.cs.ids.hackhub.repository.inmemory.InMemoryHackathonRepository;
import it.unicam.cs.ids.hackhub.repository.inmemory.InMemoryTeamRepository;
import it.unicam.cs.ids.hackhub.repository.inmemory.InMemoryUtenteRepository;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Iterazione3Test {

    @Test
    void testRegistrazioneUtente() {
        AuthController auth = new AuthController(new InMemoryUtenteRepository());
        Utente u = auth.registraUtente("Mario Rossi", "mario@unicam.it", "secret123");
        assertNotNull(u.getId());
        assertEquals("mario@unicam.it", u.getEmail());

        assertThrows(IllegalArgumentException.class,
                () -> auth.registraUtente("Mario 2", "mario@unicam.it", "secret123"));
    }

    @Test
    void testCreazioneTeamEUnicitaUtente() {
        TeamController teamCtrl = new TeamController(new InMemoryTeamRepository());
        Utente u = new Utente("u1", "Luca", "luca@unicam.it", "pass123");

        Team t = teamCtrl.creaTeam(u, "AlphaTeam");
        assertEquals("AlphaTeam", t.getNome());
        assertEquals(1, t.getDimensione());

        assertThrows(OperazioneNonConsentitaException.class,
                () -> teamCtrl.creaTeam(u, "BetaTeam"));
    }

    @Test
    void testChiusuraIscrizioniAutomatica() {
        InMemoryHackathonRepository repo = new InMemoryHackathonRepository();
        HackathonLifecycleController lifecycle = new HackathonLifecycleController(repo);

        Organizzatore org = new Organizzatore("o1", "Org", "org@unicam.it", "pwd");
        Giudice giu = new Giudice("g1", "Giu", "giu@unicam.it", "pwd");
        Mentore men = new Mentore("m1", "Men", "men@unicam.it", "pwd");

        LocalDateTime passato = LocalDateTime.now().minusHours(1);
        Hackathon conTeam = new Hackathon("h1", "Hack1", "Reg", passato, passato,
                LocalDateTime.now().plusDays(2), "Camerino", 1000.0, 4, org, giu, List.of(men), new InIscrizioneState());
        conTeam.iscriviTeam(new Team("t1", "Team1", new Utente("u1", "A", "a@b.it", "p")));

        Hackathon senzaTeam = new Hackathon("h2", "Hack2", "Reg", passato, passato,
                LocalDateTime.now().plusDays(2), "Camerino", 1000.0, 4, org, giu, List.of(men), new InIscrizioneState());

        repo.salva(conTeam);
        repo.salva(senzaTeam);

        lifecycle.avviaHackathonScaduti(LocalDateTime.now());

        assertEquals("IN_CORSO", conTeam.getStato().getNomeStato());
        assertEquals("CONCLUSO", senzaTeam.getStato().getNomeStato());
    }
}

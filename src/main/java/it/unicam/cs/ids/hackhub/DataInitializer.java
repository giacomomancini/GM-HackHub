package it.unicam.cs.ids.hackhub;

import it.unicam.cs.ids.hackhub.domain.model.*;
import it.unicam.cs.ids.hackhub.domain.state.ConclusoState;
import it.unicam.cs.ids.hackhub.domain.state.InCorsoState;
import it.unicam.cs.ids.hackhub.domain.state.InIscrizioneState;
import it.unicam.cs.ids.hackhub.domain.state.InValutazioneState;
import it.unicam.cs.ids.hackhub.repository.HackathonRepository;
import it.unicam.cs.ids.hackhub.repository.TeamRepository;
import it.unicam.cs.ids.hackhub.repository.UtenteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Popola il database H2 all'avvio dell'applicazione con un dataset realistico per la demo.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private final UtenteRepository utenteRepository;
    private final TeamRepository teamRepository;
    private final HackathonRepository hackathonRepository;

    public DataInitializer(UtenteRepository utenteRepository,
                           TeamRepository teamRepository,
                           HackathonRepository hackathonRepository) {
        this.utenteRepository = utenteRepository;
        this.teamRepository = teamRepository;
        this.hackathonRepository = hackathonRepository;
    }

    @Override
    public void run(String... args) {
        if (!hackathonRepository.trovaTutti().isEmpty()) {
            return;
        }

        // Staff
        Organizzatore org1 = new Organizzatore("org-1", "Andrea Polini", "andrea.polini@unicam.it", "admin123");
        Organizzatore org2 = new Organizzatore("org-2", "Chiara Ferretti", "chiara.ferretti@unicam.it", "admin123");
        Giudice giu1 = new Giudice("giu-1", "Andrea Morichetta", "andrea.morichetta@unicam.it", "admin123");
        Giudice giu2 = new Giudice("giu-2", "Matteo Pellegrini", "matteo.pellegrini@unicam.it", "admin123");
        Mentore men1 = new Mentore("men-1", "Tommaso Fontana", "tommaso.fontana@studenti.unicam.it", "mentor123");
        Mentore men2 = new Mentore("men-2", "Federica Gallo", "federica.gallo@studenti.unicam.it", "mentor123");
        Mentore men3 = new Mentore("men-3", "Davide Lombardi", "davide.lombardi@studenti.unicam.it", "mentor123");
        List.of(org1, org2, giu1, giu2, men1, men2, men3).forEach(utenteRepository::salva);

        // 100 Studenti partecipanti
        String[] nomi = {"Luca", "Sara", "Marco", "Elena", "Giulia", "Matteo", "Alessandro", "Sofia", "Lorenzo", "Martina"};
        String[] cognomi = {"Bianchi", "Rossi", "Verdi", "Conti", "Esposito", "Romano", "Ricci", "Marino", "Greco", "Bruno"};

        List<Utente> studenti = new ArrayList<>();
        int idx = 1;
        for (String nome : nomi) {
            for (String cognome : cognomi) {
                String email = nome.toLowerCase() + "." + cognome.toLowerCase() + "@studenti.unicam.it";
                Utente u = new Utente("u-" + idx, nome + " " + cognome, email, "pass1234");
                utenteRepository.salva(u);
                studenti.add(u);
                idx++;
            }
        }

        // 25 Team da 4 membri ciascuno
        String[] nomiTeam = {
            "UNICAM Coders", "Camerino Dev", "Sibillini Tech", "Marche Innovators", "Byte Busters",
            "Code Crafters", "Cloud Ninjas", "AI Pioneers", "Green Stack", "Cyber Wolves",
            "Data Miners", "Pixel Forge", "NextGen Devs", "Quantum Leap", "Agile Minds",
            "Backend Titans", "FullStack Heroes", "OpenSource Club", "App Builders", "Smart Campus",
            "Net Runners", "Logic Gate", "DevOps Squad", "Algo Masters", "Bug Hunters"
        };

        List<Team> teams = new ArrayList<>();
        for (int t = 0; t < 25; t++) {
            int base = t * 4;
            Team team = new Team("team-" + (t + 1), nomiTeam[t], studenti.get(base));
            team.aggiungiMembro(studenti.get(base + 1));
            team.aggiungiMembro(studenti.get(base + 2));
            team.aggiungiMembro(studenti.get(base + 3));
            teamRepository.salva(team);
            teams.add(team);
        }

        LocalDateTime now = LocalDateTime.now();

        // 1. Hackathon IN_ISCRIZIONE (con 6 team iscritti)
        Hackathon h1 = new Hackathon(
                "hack-1", "UNICAM Spring Hackathon",
                "Sviluppare un prototipo sostenibile per la transizione digitale in 48 ore.",
                now.plusDays(3), now.plusDays(4), now.plusDays(6),
                "Camerino - Polo Lodovici", 1500.0, 4, org1, giu1, List.of(men1, men2), new InIscrizioneState()
        );
        for (int i = 0; i < 6; i++) h1.iscriviTeam(teams.get(i));
        hackathonRepository.salva(h1);

        // 2. Hackathon IN_CORSO (con 8 team iscritti e prime sottomissioni/supporto)
        Hackathon h2 = new Hackathon(
                "hack-2", "AI & Cloud Challenge",
                "Soluzioni innovative basate su microservizi e intelligenza artificiale.",
                now.minusDays(2), now.minusDays(1), now.plusDays(1),
                "Online", 2500.0, 5, org1, giu2, List.of(men2, men3), new InCorsoState()
        );
        for (int i = 6; i < 14; i++) h2.aggiungiTeamIscritto(teams.get(i));
        h2.aggiungiSottomissione(new Sottomissione("sub-1", "team-7", "EcoCloud", "Monitoraggio consumi cloud", "https://github.com/unicam/ecocloud"));
        h2.aggiungiRichiestaSupporto(new RichiestaSupporto("req-1", "team-8", "Deploy Docker", "Errore di connessione al DB H2 in container."));
        hackathonRepository.salva(h2);

        // 3. Hackathon IN_VALUTAZIONE (con 6 team e sottomissioni da valutare)
        Hackathon h3 = new Hackathon(
                "hack-3", "Smart Cities Marche",
                "Applicazioni per la mobilità sostenibile e il turismo nei borghi.",
                now.minusDays(7), now.minusDays(5), now.minusDays(1),
                "Ascoli Piceno", 3000.0, 4, org2, giu1, List.of(men1, men3), new InValutazioneState()
        );
        for (int i = 14; i < 20; i++) h3.aggiungiTeamIscritto(teams.get(i));
        h3.aggiungiSottomissione(new Sottomissione("sub-2", "team-15", "BorgoSmart", "App guida AR per centri storici", "https://github.com/unicam/borgosmart"));
        h3.aggiungiSottomissione(new Sottomissione("sub-3", "team-16", "BusVerde", "Ottimizzazione tratte extraurbane", "https://github.com/unicam/busverde"));
        hackathonRepository.salva(h3);

        // 4. Hackathon CONCLUSO (con vincitore proclamato)
        Hackathon h4 = new Hackathon(
                "hack-4", "CyberSecurity Cup 2025",
                "Analisi vulnerabilità e messa in sicurezza di infrastrutture critiche.",
                now.minusDays(20), now.minusDays(18), now.minusDays(15),
                "Camerino - Aula Magna", 2000.0, 4, org2, giu2, List.of(men1), new ConclusoState()
        );
        for (int i = 20; i < 25; i++) h4.aggiungiTeamIscritto(teams.get(i));
        Sottomissione subVincente = new Sottomissione("sub-4", "team-21", "ShieldNet", "Firewall adattivo basato su eBPF", "https://github.com/unicam/shieldnet");
        subVincente.assegnaValutazione(new Valutazione(9.5, "Architettura solida e ottima presentazione.", giu2));
        h4.aggiungiSottomissione(subVincente);
        h4.impostaVincitore("team-21");
        hackathonRepository.salva(h4);
    }
}

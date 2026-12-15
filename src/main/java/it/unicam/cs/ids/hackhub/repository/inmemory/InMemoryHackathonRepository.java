package it.unicam.cs.ids.hackhub.repository.inmemory;

import it.unicam.cs.ids.hackhub.domain.model.Hackathon;
import it.unicam.cs.ids.hackhub.repository.HackathonRepository;

import java.time.LocalDateTime;
import java.util.*;

/**
 * Implementazione in-memory del repository Hackathon (usata nei test unitari e nelle prime iterazioni).
 */
public class InMemoryHackathonRepository implements HackathonRepository {
    private final Map<String, Hackathon> store = new HashMap<>();

    @Override
    public void salva(Hackathon hackathon) {
        store.put(hackathon.getId(), hackathon);
    }

    @Override
    public Optional<Hackathon> trovaPerId(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Hackathon> trovaTutti() {
        return new ArrayList<>(store.values());
    }

    @Override
    public List<Hackathon> trovaInIscrizioneScaduti(LocalDateTime now) {
        List<Hackathon> risultato = new ArrayList<>();
        for (Hackathon h : store.values()) {
            if ("IN_ISCRIZIONE".equals(h.getStato().getNomeStato())
                    && !h.getScadenzaIscrizioni().isAfter(now)) {
                risultato.add(h);
            }
        }
        return risultato;
    }
}

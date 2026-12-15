package it.unicam.cs.ids.hackhub.repository.inmemory;

import it.unicam.cs.ids.hackhub.domain.model.Utente;
import it.unicam.cs.ids.hackhub.repository.UtenteRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class InMemoryUtenteRepository implements UtenteRepository {
    private final Map<String, Utente> store = new HashMap<>();

    @Override
    public void salva(Utente utente) {
        store.put(utente.getId(), utente);
    }

    @Override
    public Optional<Utente> trovaPerId(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Optional<Utente> trovaPerEmail(String email) {
        return store.values().stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    @Override
    public boolean esistePerEmail(String email) {
        return trovaPerEmail(email).isPresent();
    }
}

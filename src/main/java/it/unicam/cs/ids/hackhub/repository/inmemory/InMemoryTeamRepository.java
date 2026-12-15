package it.unicam.cs.ids.hackhub.repository.inmemory;

import it.unicam.cs.ids.hackhub.domain.model.Team;
import it.unicam.cs.ids.hackhub.domain.model.Utente;
import it.unicam.cs.ids.hackhub.repository.TeamRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class InMemoryTeamRepository implements TeamRepository {
    private final Map<String, Team> store = new HashMap<>();

    @Override
    public void salva(Team team) {
        store.put(team.getId(), team);
    }

    @Override
    public Optional<Team> trovaPerId(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public boolean esisteUtenteInTeam(Utente utente) {
        return store.values().stream()
                .anyMatch(t -> t.getMembri().contains(utente));
    }

    @Override
    public boolean esistePerNome(String nome) {
        return store.values().stream()
                .anyMatch(t -> t.getNome().equalsIgnoreCase(nome));
    }
}

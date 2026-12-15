package it.unicam.cs.ids.hackhub.repository.jpa;

import it.unicam.cs.ids.hackhub.domain.model.Team;
import it.unicam.cs.ids.hackhub.domain.model.Utente;
import it.unicam.cs.ids.hackhub.repository.TeamRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JpaTeamRepository implements TeamRepository {

    private final SpringDataTeamJpa jpa;

    public JpaTeamRepository(SpringDataTeamJpa jpa) {
        this.jpa = jpa;
    }

    @Override
    public void salva(Team team) {
        jpa.save(team);
    }

    @Override
    public Optional<Team> trovaPerId(String id) {
        return jpa.findById(id);
    }

    @Override
    public boolean esisteUtenteInTeam(Utente utente) {
        return jpa.existsByMembriContaining(utente);
    }

    @Override
    public boolean esistePerNome(String nome) {
        return jpa.existsByNomeIgnoreCase(nome);
    }
}

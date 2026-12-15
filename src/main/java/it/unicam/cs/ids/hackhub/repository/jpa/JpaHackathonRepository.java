package it.unicam.cs.ids.hackhub.repository.jpa;

import it.unicam.cs.ids.hackhub.domain.model.Hackathon;
import it.unicam.cs.ids.hackhub.repository.HackathonRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class JpaHackathonRepository implements HackathonRepository {

    private final SpringDataHackathonJpa jpa;

    public JpaHackathonRepository(SpringDataHackathonJpa jpa) {
        this.jpa = jpa;
    }

    @Override
    public void salva(Hackathon hackathon) {
        jpa.save(hackathon);
    }

    @Override
    public Optional<Hackathon> trovaPerId(String id) {
        return jpa.findById(id);
    }

    @Override
    public List<Hackathon> trovaTutti() {
        return jpa.findAll();
    }

    @Override
    public List<Hackathon> trovaInIscrizioneScaduti(LocalDateTime now) {
        return jpa.findByNomeStatoAndScadenzaIscrizioniLessThanEqual("IN_ISCRIZIONE", now);
    }
}

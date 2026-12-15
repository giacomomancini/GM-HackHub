package it.unicam.cs.ids.hackhub.repository.jpa;

import it.unicam.cs.ids.hackhub.domain.model.Utente;
import it.unicam.cs.ids.hackhub.repository.UtenteRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JpaUtenteRepository implements UtenteRepository {

    private final SpringDataUtenteJpa jpa;

    public JpaUtenteRepository(SpringDataUtenteJpa jpa) {
        this.jpa = jpa;
    }

    @Override
    public void salva(Utente utente) {
        jpa.save(utente);
    }

    @Override
    public Optional<Utente> trovaPerId(String id) {
        return jpa.findById(id);
    }

    @Override
    public Optional<Utente> trovaPerEmail(String email) {
        return jpa.findByEmailIgnoreCase(email);
    }

    @Override
    public boolean esistePerEmail(String email) {
        return jpa.existsByEmailIgnoreCase(email);
    }
}

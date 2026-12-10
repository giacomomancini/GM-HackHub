package it.unicam.cs.ids.hackhub.domain.model;

import jakarta.persistence.*;
import java.util.Objects;

/**
 * Rappresenta un utente registrato alla piattaforma HackHub.
 */
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class Utente {
    @Id
    private String id;
    private String nome;
    @Column(unique = true, nullable = false)
    private String email;
    private String password;

    protected Utente() {
    }

    public Utente(String id, String nome, String email, String password) {
        this.id = Objects.requireNonNull(id, "L'id utente non può essere nullo");
        this.nome = Objects.requireNonNull(nome, "Il nome utente non può essere nullo");
        this.email = Objects.requireNonNull(email, "L'email non può essere nulla");
        this.password = Objects.requireNonNull(password, "La password non può essere nulla");
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public boolean verificaPassword(String passwordDaVerificare) {
        return this.password.equals(passwordDaVerificare);
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Utente utente)) return false;
        return Objects.equals(id, utente.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}

package it.unicam.cs.ids.hackhub.domain.model;

import jakarta.persistence.Entity;

/**
 * Membro dello Staff assegnabile a un hackathon.
 */
@Entity
public abstract class MembroStaff extends Utente {
    private String ruolo;

    protected MembroStaff() {
    }

    public MembroStaff(String id, String nome, String email, String password, String ruolo) {
        super(id, nome, email, password);
        this.ruolo = ruolo;
    }

    public String getRuolo() {
        return ruolo;
    }
}

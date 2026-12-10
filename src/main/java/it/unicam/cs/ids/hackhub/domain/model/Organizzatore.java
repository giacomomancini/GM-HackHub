package it.unicam.cs.ids.hackhub.domain.model;

import jakarta.persistence.Entity;

@Entity
public class Organizzatore extends MembroStaff {
    protected Organizzatore() {
    }

    public Organizzatore(String id, String nome, String email, String password) {
        super(id, nome, email, password, "ORGANIZZATORE");
    }
}

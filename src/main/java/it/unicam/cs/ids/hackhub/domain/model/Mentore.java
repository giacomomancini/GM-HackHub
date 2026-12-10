package it.unicam.cs.ids.hackhub.domain.model;

import jakarta.persistence.Entity;

@Entity
public class Mentore extends MembroStaff {
    protected Mentore() {
    }

    public Mentore(String id, String nome, String email, String password) {
        super(id, nome, email, password, "MENTORE");
    }
}

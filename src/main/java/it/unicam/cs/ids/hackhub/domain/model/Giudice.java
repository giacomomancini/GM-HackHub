package it.unicam.cs.ids.hackhub.domain.model;

import jakarta.persistence.Entity;

@Entity
public class Giudice extends MembroStaff {
    protected Giudice() {
    }

    public Giudice(String id, String nome, String email, String password) {
        super(id, nome, email, password, "GIUDICE");
    }
}

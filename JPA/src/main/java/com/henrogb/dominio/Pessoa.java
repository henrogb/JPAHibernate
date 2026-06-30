package com.henrogb.dominio;

import java.io.Serializable;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Pessoa implements Serializable{
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;
    private String email;
    private String nome;

    @Override
    public String toString() {
        return "Pessoa [Id=" + Id + ", email=" + email + ", nome=" + nome + "]";
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Pessoa(int id, String email, String nome) {
        Id = id;
        this.email = email;
        this.nome = nome;
    }

    // JPA requires a no-arg constructor
    public Pessoa() {
    }

    
}

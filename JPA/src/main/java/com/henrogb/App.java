package com.henrogb;

import com.henrogb.dominio.Pessoa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class App {
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa();
        p1.setEmail("gilso@gmail.com");
        p1.setNome("gilso silva");

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("exemplo-jpa");
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(p1);
        em.getTransaction().commit();
        System.out.println("Pessoa salva com sucesso: " + p1);
        
    }
}

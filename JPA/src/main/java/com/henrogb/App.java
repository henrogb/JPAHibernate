package com.henrogb;

import com.henrogb.dominio.Pessoa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class App {
    public static void main(String[] args) {
        ///inserção de obj no banco de dados
//***************************************************************************************** */
        // Pessoa p1 = new Pessoa();
        // p1.setEmail("gilso@gmail.com");
        // p1.setNome("gilso silva");

        // EntityManagerFactory emf = Persistence.createEntityManagerFactory("exemplo-jpa");
        // EntityManager em = emf.createEntityManager();

        // em.getTransaction().begin();
        // em.persist(p1);
        // em.getTransaction().commit();
    
        // System.out.println("Pessoa salva com sucesso: " + p1);
//****************************************************************************************** */
        // EntityManagerFactory emf = Persistence.createEntityManagerFactory("exemplo-jpa");
        // EntityManager em = emf.createEntityManager();

        // Pessoa p = em.find(Pessoa.class, 1);

        // System.out.println(p);
        // System.out.println("pronto");

// ********************************************************************************************

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("exemplo-jpa");
        EntityManager em = emf.createEntityManager();
        
        Pessoa p = em.find(Pessoa.class, 1);
        em.getTransaction().begin();
        em.remove(p);
        em.getTransaction().commit();

        System.out.println("pronto");
    }
}

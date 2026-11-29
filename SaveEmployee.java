package com;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class SaveEmployee {

    public static void main(String[] args) {

        Employee e = new Employee();
        e.setId(1);
        e.setName("soniya");
        e.setGender("male");
        e.setSal(100000000000l);
        e.setJob("clerk");

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("dev");

        EntityManager em = emf.createEntityManager();

        EntityTransaction et = em.getTransaction();

        et.begin();

        em.persist(e);

        et.commit();

        System.out.println("data saved..");

    }
}


package com;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class FetchById {
 public static void main(String[] args) {
  EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("dev");

        EntityManager em = emf.createEntityManager();
        
        Employee e = em.find(Employee.class,1);
        
        if(e!=null) {
         System.out.println(e);
        }
        else {
         System.out.println("data not found");
        }
 }
}
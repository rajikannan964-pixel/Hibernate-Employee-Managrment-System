package com;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class FetchByName {
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		
	Query q  =	em.createQuery("select e from Employee e where e.name = 'soniya' ");
		
	Object o = q.getSingleResult();
	
	Employee e = (Employee) o;
	
	System.out.println(e);
	
	
	}

}
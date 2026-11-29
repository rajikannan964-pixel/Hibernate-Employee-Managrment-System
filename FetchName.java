package com;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class FetchName {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		
	Query q = 	em.createQuery("select e.name from Employee e");
	
	List<String> list =   q.getResultList();
	
	for(String e : list) {
		System.out.println(e);
	}
		
	}

}

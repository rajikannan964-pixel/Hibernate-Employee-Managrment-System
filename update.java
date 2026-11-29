  package com;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class update {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		Employee e=em.find(Employee.class, 1);
		System.out.println(e);
		if(e!=null) {
			e.setSal(2000);
			et.begin();
			em.merge(e);
			et.commit();
		}else {
			System.out.println("data not found");
		}
	}

}

package com;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class delete {
	public static void main(String []args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		Employee e =em.find(Employee.class, 1);
		if(e!=null) {
			et.begin();
			em.remove(e);
			et.commit();
			System.out.println("data deleted");
		}else {
			System.out.println("data not found!!!");
		}
	}

}

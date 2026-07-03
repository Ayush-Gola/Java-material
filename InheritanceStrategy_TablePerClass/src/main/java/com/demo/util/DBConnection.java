package com.demo.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DBConnection {
	private static final EntityManagerFactory emf;
	static {
		emf = Persistence.createEntityManagerFactory("JPADemo");
	}
	public static EntityManager getEntityManager() {
		return emf.createEntityManager();
	}
}
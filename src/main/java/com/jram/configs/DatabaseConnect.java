package com.jram.configs;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.HashMap;
import java.util.Map;

public class DatabaseConnect {

	private static DatabaseConnect instance;

	private Map<String, EntityManagerFactory> emfMap = new HashMap<>();

	private DatabaseConnect() {
		emfMap.put("PU_MYSQL", Persistence.createEntityManagerFactory("PU_MYSQL"));
		emfMap.put("PU_POSTGRES", Persistence.createEntityManagerFactory("PU_POSTGRES"));
	}

	public static synchronized DatabaseConnect getInstance() {
		if (instance == null) {
			instance = new DatabaseConnect();
		}
		return instance;
	}

	public EntityManager getEntityManager(String persistenceUnitName) {
		EntityManagerFactory emf = emfMap.get(persistenceUnitName);
		if (emf == null) {
			throw new IllegalArgumentException("No existe la unidad de persistencia: " + persistenceUnitName);
		}
		return emf.createEntityManager();
	}

	public void close() {
		emfMap.values().forEach(EntityManagerFactory::close);
	}
}

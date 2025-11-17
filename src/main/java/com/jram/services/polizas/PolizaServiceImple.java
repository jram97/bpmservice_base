package com.jram.services.polizas;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import com.jram.configs.DatabaseConnect;
import com.jram.entities.Poliza;
import com.jram.services.polizas.dtos.PolizaDTO;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;

public class PolizaServiceImple implements PolizaService {

	@Override
	public PolizaDTO buscarPolizaPorIdepol(String database, Long id) {
		EntityManager em = null;
		try {
			em = DatabaseConnect.getInstance().getEntityManager(database);

			Poliza poliza = em.find(Poliza.class, id);
			if (poliza == null) {
				return null; // o lanza excepción
			}
			em.refresh(poliza);
			return new PolizaDTO(poliza);

		} finally {
			if (em != null && em.isOpen()) {
				em.close();
			}
		}
	}

	@Override
	public List<PolizaDTO> buscarPolizas(String database) {
		EntityManager em = null;
		try {
			em = DatabaseConnect.getInstance().getEntityManager(database);

			List<Poliza> polizas = em.createQuery("SELECT p FROM Poliza p", Poliza.class).getResultList();

			return polizas.stream().map(PolizaDTO::new).collect(Collectors.toList());

		} finally {
			if (em != null && em.isOpen()) {
				em.close();
			}
		}
	}

	@Override
	public PolizaDTO crearPoliza(String database, PolizaDTO poliza) {
		EntityManager em = null;
		try {
			em = DatabaseConnect.getInstance().getEntityManager(database);

			em.getTransaction().begin();

			StoredProcedureQuery query = em.createStoredProcedureQuery("insertar_poliza");

			query.registerStoredProcedureParameter(1, String.class, ParameterMode.IN);
			query.registerStoredProcedureParameter(2, String.class, ParameterMode.IN);
			query.registerStoredProcedureParameter(3, String.class, ParameterMode.IN);
			query.registerStoredProcedureParameter(4, Double.class, ParameterMode.IN);
			query.registerStoredProcedureParameter(5, Date.class, ParameterMode.IN);
			query.registerStoredProcedureParameter(6, Date.class, ParameterMode.IN);

			query.setParameter(1, poliza.getAsegurado());
			query.setParameter(2, poliza.getTipo());
			query.setParameter(3, poliza.getNumeroPoliza());
			query.setParameter(4, poliza.getPrima());
			query.setParameter(5, java.sql.Date.valueOf(poliza.getFechaInicio()));
			query.setParameter(6, java.sql.Date.valueOf(poliza.getFechaFin()));

			query.execute();

			em.getTransaction().commit();

			Poliza polizaEntity = em
					.createQuery("SELECT p FROM Poliza p WHERE p.numeroPoliza = :numeroPoliza", Poliza.class)
					.setParameter("numeroPoliza", poliza.getNumeroPoliza()).getSingleResult();

			return new PolizaDTO(polizaEntity);

		} catch (Exception e) {
			if (em != null && em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			e.printStackTrace();
			throw new RuntimeException("Error al crear póliza", e);
		} finally {
			if (em != null && em.isOpen()) {
				em.close();
			}
		}
	}
}

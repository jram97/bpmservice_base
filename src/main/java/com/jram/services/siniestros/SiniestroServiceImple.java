package com.jram.services.siniestros;

import java.util.List;
import java.util.stream.Collectors;

import com.jram.configs.DatabaseConnect;
import com.jram.entities.Siniestro;
import com.jram.services.siniestros.dtos.SiniestroDTO;

import jakarta.persistence.EntityManager;

public class SiniestroServiceImple implements SiniestroService {

	@Override
	public List<SiniestroDTO> buscarSiniestros(String database) {
		EntityManager em = null;
		try {
			em = DatabaseConnect.getInstance().getEntityManager(database);

			List<Siniestro> siniestro = em.createQuery("SELECT p FROM Siniestro p", Siniestro.class).getResultList();

			return siniestro.stream().map(SiniestroDTO::new).collect(Collectors.toList());

		} finally {
			if (em != null && em.isOpen()) {
				em.close();
			}
		}
	}
}

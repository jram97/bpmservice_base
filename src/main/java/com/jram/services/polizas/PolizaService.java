package com.jram.services.polizas;

import java.util.List;

import com.jram.services.polizas.dtos.PolizaDTO;

public interface PolizaService {

	PolizaDTO crearPoliza(String database, PolizaDTO poliza);

	PolizaDTO buscarPolizaPorIdepol(String database, Long id);
	
	List<PolizaDTO> buscarPolizas(String database);
}

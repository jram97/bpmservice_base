package com.jram.services.siniestros;

import java.util.List;

import com.jram.services.siniestros.dtos.SiniestroDTO;

public interface SiniestroService {

	List<SiniestroDTO> buscarSiniestros(String database);

}

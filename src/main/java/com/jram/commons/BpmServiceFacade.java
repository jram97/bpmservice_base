package com.jram.commons;

import com.jram.services.polizas.PolizaService;
import com.jram.services.polizas.PolizaServiceImple;
import com.jram.services.siniestros.SiniestroService;
import com.jram.services.siniestros.SiniestroServiceImple;

public class BpmServiceFacade {

	public final PolizaService polizaService = new PolizaServiceImple();
	public final SiniestroService sinietroService = new SiniestroServiceImple();

}

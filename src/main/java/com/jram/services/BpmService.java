package com.jram.services;

import java.util.Arrays;
import java.util.List;

import com.jram.commons.BaseService;
import com.jram.commons.BpmServiceFacade;
import com.jram.commons.Response;
import com.jram.commons.SinParamRequest;
import com.jram.models.Curso;
import com.jram.services.polizas.dtos.BuscarPolizaPorIdRequest;
import com.jram.services.polizas.dtos.CrearPolizaRequest;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import jakarta.xml.ws.Holder;

@WebService(serviceName = "BpmService")
public class BpmService extends BaseService {
	// http://localhost:8080/BpmService-0.0.1-SNAPSHOT/BpmService?wsdl

	static BpmServiceFacade facade = new BpmServiceFacade();

	public String saludar(String nombre) {
		return "Hola, " + nombre + " saludos!!";
	}

	public List<Curso> listar() {
		return Arrays.asList(new Curso("Java"), new Curso("Jakarta"), new Curso("Python"));
	}

	public Curso crear(Curso curso) {
		return curso;
	}

	@WebMethod(operationName = "buscarPolizaPorId")
	public void buscarPolizaPorId(
			@WebParam(name = "BuscarPolizaPorIdRequest") BuscarPolizaPorIdRequest buscarPolizaPorIdRequest,
			@WebParam(name = "response", mode = WebParam.Mode.OUT) Holder<Response> res) {
		res.value = safeExecute(buscarPolizaPorIdRequest.getDatabase(),
				() -> facade.polizaService.buscarPolizaPorIdepol(buscarPolizaPorIdRequest.getDatabase(),
						buscarPolizaPorIdRequest.getBuscarPolizaPorIdParams().getId()));
	}

	@WebMethod(operationName = "buscarPolizas")
	public void buscarPoliza(@WebParam(name = "SinParamRequest") SinParamRequest sinParamRequest,
			@WebParam(name = "response", mode = WebParam.Mode.OUT) Holder<Response> res) {
		res.value = safeExecute(sinParamRequest.getDatabase(),
				() -> facade.polizaService.buscarPolizas(sinParamRequest.getDatabase()));
	}

	@WebMethod(operationName = "crearPolizas")
	public void crearPolizas(@WebParam(name = "PolizaRequest") CrearPolizaRequest crearPolizaRequest,
			@WebParam(name = "response", mode = WebParam.Mode.OUT) Holder<Response> res) {
		res.value = safeExecute(crearPolizaRequest.getDatabase(),
				() -> facade.polizaService.crearPoliza(crearPolizaRequest.getDatabase(),
						crearPolizaRequest.getPoliza()));
	}

	@WebMethod(operationName = "buscarSiniestro")
	public void buscarSiniestro(@WebParam(name = "SinParamRequest") SinParamRequest sinParamRequest,
			@WebParam(name = "response", mode = WebParam.Mode.OUT) Holder<Response> res) {
		res.value = safeExecute(sinParamRequest.getDatabase(),
				() -> facade.sinietroService.buscarSiniestros(sinParamRequest.getDatabase()));
	}
	
}

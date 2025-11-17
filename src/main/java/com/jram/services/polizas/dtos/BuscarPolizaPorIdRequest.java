package com.jram.services.polizas.dtos;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class BuscarPolizaPorIdRequest {
    
	@XmlElement(required = true)
	private String database;

	@XmlElement(required = true)
	private BuscarPolizaPorIdParams BuscarPolizaPorIdParams;

	public String getDatabase() {
		return database;
	}

	public void setDatabase(String database) {
		this.database = database;
	}

	public BuscarPolizaPorIdParams getBuscarPolizaPorIdParams() {
		return BuscarPolizaPorIdParams;
	}

	public void setBuscarPolizaPorIdParams(BuscarPolizaPorIdParams buscarPolizaPorIdParams) {
		BuscarPolizaPorIdParams = buscarPolizaPorIdParams;
	}
}

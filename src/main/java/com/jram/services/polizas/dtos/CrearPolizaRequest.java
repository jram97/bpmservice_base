package com.jram.services.polizas.dtos;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class CrearPolizaRequest {
    
	@XmlElement(required = true)
	private String database;

	@XmlElement(required = true)
	private PolizaDTO poliza;

	public String getDatabase() {
		return database;
	}

	public void setDatabase(String database) {
		this.database = database;
	}

	public PolizaDTO getPoliza() {
		return poliza;
	}

	public void setPoliza(PolizaDTO poliza) {
		this.poliza = poliza;
	}
	
}

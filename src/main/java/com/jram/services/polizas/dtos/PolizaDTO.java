package com.jram.services.polizas.dtos;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import jakarta.xml.bind.annotation.XmlAccessorType;

import java.io.Serializable;

import com.jram.commons.CommonDTO;
import com.jram.entities.Poliza;

import jakarta.xml.bind.annotation.XmlAccessType;

@XmlType(name = "Poliza")
@XmlRootElement(name = "Poliza")
@XmlAccessorType(XmlAccessType.FIELD)
public class PolizaDTO extends CommonDTO implements Serializable{
	private static final long serialVersionUID = 1L;

	private Long id;
	private String asegurado;
	private String fechaInicio;
	private String fechaFin;
	private String numeroPoliza;
	private Double prima;
	private String tipo;

	public PolizaDTO() {
	}

	public PolizaDTO(Poliza poliza) {
		this.id = poliza.getId();
		this.asegurado = poliza.getAsegurado();
		this.fechaInicio = poliza.getFechaInicio() != null ? poliza.getFechaInicio().toString() : null;
		this.fechaFin = poliza.getFechaFin() != null ? poliza.getFechaFin().toString() : null;
		this.numeroPoliza = poliza.getNumeroPoliza();
		this.prima = poliza.getPrima();
		this.tipo = poliza.getTipo();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getAsegurado() {
		return asegurado;
	}

	public void setAsegurado(String asegurado) {
		this.asegurado = asegurado;
	}

	public String getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public String getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}

	public String getNumeroPoliza() {
		return numeroPoliza;
	}

	public void setNumeroPoliza(String numeroPoliza) {
		this.numeroPoliza = numeroPoliza;
	}

	public Double getPrima() {
		return prima;
	}

	public void setPrima(Double prima) {
		this.prima = prima;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
}

package com.jram.services.siniestros.dtos;

import java.io.Serializable;

import com.jram.commons.CommonDTO;
import com.jram.entities.Siniestro;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlType(name = "Siniestro")
@XmlRootElement(name = "Siniestro")
@XmlAccessorType(XmlAccessType.FIELD)
public class SiniestroDTO extends CommonDTO implements Serializable  {

	private static final long serialVersionUID = 1L;

	private Long id;
	private String descripcion;
	private String fecha;
	private Double monto;
	private String estado;

	public SiniestroDTO() {
	}

	public SiniestroDTO(Siniestro siniestro) {
		this.id = siniestro.getId();
		this.descripcion = siniestro.getDescripcion();
		this.fecha = siniestro.getFecha() != null ? siniestro.getFecha().toString() : null;;
		this.monto = siniestro.getMonto();
		this.estado = siniestro.getEstado();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public Double getMonto() {
		return monto;
	}

	public void setMonto(Double monto) {
		this.monto = monto;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}
}

package com.jram.commons;

import com.jram.services.polizas.dtos.PolizaDTO;
import com.jram.services.siniestros.dtos.SiniestroDTO;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlSeeAlso;
import jakarta.xml.bind.annotation.XmlType;

@XmlSeeAlso({PolizaDTO.class, SiniestroDTO.class})
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType
@XmlRootElement
public abstract class CommonDTO {

}

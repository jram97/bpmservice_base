package com.jram.commons;

import java.io.Serializable;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "Response")
@XmlAccessorType(XmlAccessType.FIELD)
public class Response implements Serializable {

	private static final long serialVersionUID = 1L;

	private String database;

	private String code;

	private String message;

	@XmlElementWrapper(name = "dataList")
	@XmlElement(name = "data")
	private List<CommonDTO> data;

	public Response() {
	}

	public Response(String database, String code, String message, List<CommonDTO> data) {
		this.database = database;
		this.code = code;
		this.message = message;
		this.data = data;
	}

	public String getDatabase() {
		return database;
	}

	public void setDatabase(String database) {
		this.database = database;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public List<CommonDTO> getData() {
		return data;
	}

	public void setData(List<CommonDTO> data) {
		this.data = data;
	}
}

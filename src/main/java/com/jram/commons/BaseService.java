package com.jram.commons;

import java.util.function.Supplier;

import com.jram.utils.Utils;

import jakarta.persistence.EntityNotFoundException;

public abstract class BaseService {

	protected <T> Response safeExecute(String database, Supplier<T> logic) {
		try {
			T result = logic.get();
			return new Response(database, "200", "OK", Utils.wrapData(result));
		} catch (EntityNotFoundException e) {
			return new Response(database, "404", "No se encontró el recurso", null);
		} catch (IllegalArgumentException e) {
			return new Response(database, "400", "Parámetros inválidos", null);
		} catch (Exception e) {
			e.printStackTrace();
			return new Response(database, "500", "Error interno del servidor", null);
		}
	}
}

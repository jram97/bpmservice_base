package com.jram.utils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import com.jram.commons.CommonDTO;

public class Utils {

	public static List<CommonDTO> wrapData(Object result) {
		if (result == null) {
			return Collections.emptyList();
		} else if (result instanceof Collection<?>) {
			// Solo elementos que sean instancia de CommonDTO
			Collection<?> collection = (Collection<?>) result;
			List<CommonDTO> list = new ArrayList<>();
			for (Object obj : collection) {
				if (obj instanceof CommonDTO) {
					list.add((CommonDTO) obj);
				} else {
					throw new IllegalArgumentException("Elemento no implementa CommonDTO: " + obj.getClass());
				}
			}
			return list;
		} else if (result.getClass().isArray()) {
			Object[] array = (Object[]) result;
			List<CommonDTO> list = new ArrayList<>();
			for (Object obj : array) {
				if (obj instanceof CommonDTO) {
					list.add((CommonDTO) obj);
				} else {
					throw new IllegalArgumentException("Elemento no implementa CommonDTO: " + obj.getClass());
				}
			}
			return list;
		} else {
			if (result instanceof CommonDTO) {
				return List.of((CommonDTO) result);
			} else {
				throw new IllegalArgumentException("Objeto no implementa CommonDTO: " + result.getClass());
			}
		}
	}

}

package com.common;

import java.lang.reflect.Field;
import java.util.Objects;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;

public class MyResponse {

	/**
	 * dto中值是null时，转换成空字符串""
	 * @param dto
	 * @return dto
	 */
	public static <T> T buildNullToEmpty(T dto) {
		if (dto == null) {
			return null;
		}
		for (Field field : ArrayUtils.addAll(dto.getClass().getDeclaredFields()
								,dto.getClass().getSuperclass().getDeclaredFields())) {
			if (!field.getType().isAssignableFrom(String.class)) {
				continue;
			}
			field.setAccessible(true);
			try {
				String value = (String)field.get(dto);
				if (Objects.isNull(value)) {
					field.set(dto,"");
				}
			}catch(IllegalArgumentException | IllegalAccessException e) {
				throw new RuntimeException(e);
			}
		}
		return dto;
	}

	/**
	 * dto中值是空字符串""时，转换成null
	 * @param dto
	 * @return dto
	 */
	public <T> T buildEmptyToNull(T dto) {
		if (dto == null) {
			return null;
		}
		for (Field field : ArrayUtils.addAll(dto.getClass().getDeclaredFields()
								,dto.getClass().getSuperclass().getDeclaredFields())) {
			if (!field.getType().isAssignableFrom(String.class)) {
				continue;
			}
			field.setAccessible(true);
			try {
				String value = (String)field.get(dto);
				if (StringUtils.isEmpty(value)) {
					field.set(dto,null);
				}
			}catch(IllegalArgumentException | IllegalAccessException e) {
				throw new RuntimeException(e);
			}
		}
		return dto;
	}
}

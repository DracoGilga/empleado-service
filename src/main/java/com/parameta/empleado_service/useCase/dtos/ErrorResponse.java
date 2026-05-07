// empleado_service/useCase/dtos/ErrorResponse.java
package com.parameta.empleado_service.useCase.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse {
	private String code;
	private String message;
	private String details;
}
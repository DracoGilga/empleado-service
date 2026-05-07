// empleado_service/useCase/dtos/EmployeeResponseDTO.java
package com.parameta.empleado_service.useCase.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeResponseDTO {
	private String fullName;
	private String currentAge;
	private String bindingTime;
	private String status;
}
// empleado_service/useCase/dtos/EmployeeRequestDTO.java
package com.parameta.empleado_service.useCase.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

@Data
@Builder
@AllArgsConstructor 
@NoArgsConstructor 
public class EmployeeRequestDTO {
	private String firstName;
	private String lastName;
	private String documentType;
	private String documentNumber;
	
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private LocalDate birthDate;
	
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private LocalDate bindingDate;
	
	private String position;
	private Double salary;
}
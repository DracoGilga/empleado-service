// empleado_service/controller/EmployeeRestController.java
package com.parameta.empleado_service.controllers;

import com.parameta.empleado_service.useCase.dtos.EmployeeRequestDTO;
import com.parameta.empleado_service.useCase.useCasePorts.SaveEmployeeInputPort;
import com.parameta.empleado_service.presenters.EmployeePresenter;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
@Tag(name = "Employee Controller", description = "Endpoints para la gestión y registro de empleados optimizados con ")
public class EmployeeRestController {

	private final SaveEmployeeInputPort inputPort;
	private final EmployeePresenter presenter;

	@Operation(summary = "Guardar empleado mediante POST (JSON Body)", 
			   description = "Recibe un objeto JSON con la información del empleado.")
	@PostMapping("/save")
	public ResponseEntity<?> saveEmployeePost(@RequestBody EmployeeRequestDTO dto) {
		var response = inputPort.execute(dto);
		return presenter.prepareSuccessView(response);
	}

	@Operation(summary = "Guardar empleado mediante GET (URL Params)", 
			   description = "Recibe los atributos por parámetros de consulta en la URL.")
	@GetMapping("/save")
	public ResponseEntity<?> saveEmployeeGet(
			@RequestParam String firstName,
			@RequestParam String lastName,
			@RequestParam String documentType,
			@RequestParam String documentNumber,
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate birthDate,
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate bindingDate,
			@RequestParam String position,
			@RequestParam Double salary
	) {
		EmployeeRequestDTO dto = EmployeeRequestDTO.builder()
				.firstName(firstName)
				.lastName(lastName)
				.documentType(documentType)
				.documentNumber(documentNumber)
				.birthDate(birthDate)
				.bindingDate(bindingDate)
				.position(position)
				.salary(salary)
				.build();

		var response = inputPort.execute(dto);
		return presenter.prepareSuccessView(response);
	}
}
// empleado_service/useCase/interactors/SaveEmployeeInteractor.java
package com.parameta.empleado_service.useCase.interactors;

import com.parameta.empleado_service.useCase.useCasePorts.SaveEmployeeInputPort;
import com.parameta.empleado_service.useCase.useCasePorts.SaveEmployeeOutputPort;
import com.parameta.empleado_service.useCase.dtos.EmployeeRequestDTO;
import com.parameta.empleado_service.useCase.dtos.EmployeeResponseDTO;
import com.parameta.empleado_service.domain.entities.Employee;

public class SaveEmployeeInteractor implements SaveEmployeeInputPort {

	private final SaveEmployeeOutputPort outputPort;

	public SaveEmployeeInteractor(SaveEmployeeOutputPort outputPort) {
		this.outputPort = outputPort;
	}

	@Override
	public EmployeeResponseDTO execute(EmployeeRequestDTO requestDTO) {
		validateRequest(requestDTO);

		Employee employee = Employee.builder()
				.firstName(requestDTO.getFirstName())
				.lastName(requestDTO.getLastName())
				.documentType(requestDTO.getDocumentType())
				.documentNumber(requestDTO.getDocumentNumber())
				.birthDate(requestDTO.getBirthDate())
				.bindingDate(requestDTO.getBindingDate())
				.position(requestDTO.getPosition())
				.salary(requestDTO.getSalary())
				.build();

		if (!employee.isOfLegalAge()) {
			throw new IllegalArgumentException("El empleado debe ser mayor de edad.");
		}

		Employee savedEmployee = outputPort.save(employee);

		return EmployeeResponseDTO.builder()
				.fullName(savedEmployee.getFirstName() + " " + savedEmployee.getLastName())
				.currentAge(savedEmployee.getCurrentAge())   
				.bindingTime(savedEmployee.getBindingTime()) 
				.status("Success - Guardado vía SOAP")
				.build();
	}

	private void validateRequest(EmployeeRequestDTO dto) {
		if (isNullOrEmpty(dto.getFirstName()) || isNullOrEmpty(dto.getLastName()) ||
			isNullOrEmpty(dto.getDocumentType()) || isNullOrEmpty(dto.getDocumentNumber()) ||
			isNullOrEmpty(dto.getPosition()) || dto.getBirthDate() == null || 
			dto.getBindingDate() == null || dto.getSalary() == null) {
			
			throw new IllegalArgumentException("Todos los campos son obligatorios y no pueden estar vacíos.");
		}
	}

	private boolean isNullOrEmpty(String str) {
		return str == null || str.trim().isEmpty();
	}
}
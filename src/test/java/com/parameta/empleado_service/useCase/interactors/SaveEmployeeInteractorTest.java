package com.parameta.empleado_service.useCase.interactors;

import com.parameta.empleado_service.domain.entities.Employee;
import com.parameta.empleado_service.useCase.dtos.EmployeeRequestDTO;
import com.parameta.empleado_service.useCase.dtos.EmployeeResponseDTO;
import com.parameta.empleado_service.useCase.useCasePorts.SaveEmployeeOutputPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SaveEmployeeInteractorTest {

	@Mock
	private SaveEmployeeOutputPort outputPort;

	@InjectMocks
	private SaveEmployeeInteractor interactor;

	private EmployeeRequestDTO validRequest;

	@BeforeEach
	void setUp() {
		validRequest = EmployeeRequestDTO.builder()
				.firstName("Cesar")
				.lastName("Gonzalez Lopez")
				.documentType("DNI")
				.documentNumber("1098765432")
				.birthDate(LocalDate.of(1998, 10, 6))
				.bindingDate(LocalDate.of(2024, 1, 1))
				.position("JavaEngineer")
				.salary(5500.50)
				.build();
	}

	@Test
	@DisplayName("Debería lanzar excepción si algún campo obligatorio es nulo o vacío")
	void shouldThrowExceptionWhenFieldsAreMissing() {
		validRequest.setFirstName("");
		
		Exception exception = assertThrows(IllegalArgumentException.class, () -> {
			interactor.execute(validRequest);
		});

		assertEquals("Todos los campos son obligatorios y no pueden estar vacíos.", exception.getMessage());
		verify(outputPort, never()).save(any());
	}

	@Test
	@DisplayName("Debería lanzar excepción si el empleado es menor de edad")
	void shouldThrowExceptionWhenEmployeeIsUnderage() {
		validRequest.setBirthDate(LocalDate.now().minusYears(10));

		Exception exception = assertThrows(IllegalArgumentException.class, () -> {
			interactor.execute(validRequest);
		});

		assertEquals("El empleado debe ser mayor de edad.", exception.getMessage());
		verify(outputPort, never()).save(any());
	}

	@Test
	@DisplayName("Debería guardar exitosamente y devolver el DTO con datos calculados")
	void shouldExecuteSuccessfullyWhenRequestIsValid() {
		Employee mockSaved = Employee.builder()
				.firstName("Cesar")
				.lastName("Gonzalez Lopez")
				.birthDate(validRequest.getBirthDate())
				.bindingDate(validRequest.getBindingDate())
				.build();
		
		when(outputPort.save(any(Employee.class))).thenReturn(mockSaved);

		EmployeeResponseDTO response = interactor.execute(validRequest);

		assertNotNull(response);
		assertEquals("Cesar Gonzalez Lopez", response.getFullName());
		assertEquals("Success - Guardado vía SOAP", response.getStatus());
		
		verify(outputPort, times(1)).save(any(Employee.class));
	}
}
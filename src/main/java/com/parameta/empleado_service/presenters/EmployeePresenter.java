// empleado_service/presenters/EmployeePresenter.java
package com.parameta.empleado_service.presenters;

import com.parameta.empleado_service.useCase.dtos.EmployeeResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class EmployeePresenter {

	public ResponseEntity<EmployeeResponseDTO> prepareSuccessView(EmployeeResponseDTO response) {
		return ResponseEntity.ok(response);
	}

	public ResponseEntity<String> prepareFailView(String error) {
		return ResponseEntity.badRequest().body(error);
	}
}
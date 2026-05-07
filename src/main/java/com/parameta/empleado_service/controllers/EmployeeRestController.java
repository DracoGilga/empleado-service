// empleado_service/controller/EmployeeRestController.java
package com.parameta.empleado_service.controllers;

import com.parameta.empleado_service.useCase.dtos.EmployeeRequestDTO;
import com.parameta.empleado_service.useCase.useCasePorts.SaveEmployeeInputPort;
import com.parameta.empleado_service.presenters.EmployeePresenter; // NUEVO
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeRestController {

    private final SaveEmployeeInputPort inputPort;
    private final EmployeePresenter presenter;

    @GetMapping("/save")
    public ResponseEntity<?> saveEmployee(
            @RequestParam String firstName,
            @RequestParam String lastName,
            @RequestParam String documentType,
            @RequestParam String documentNumber,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate birthDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate bindingDate,
            @RequestParam String position,
            @RequestParam Double salary
    ) {
        if (firstName == null || firstName.isEmpty()) {
            return ResponseEntity.badRequest().body("First name is required");
        }

        EmployeeRequestDTO dto = new EmployeeRequestDTO();
        dto.setFirstName(firstName);
        dto.setLastName(lastName);
        dto.setDocumentNumber(documentNumber);
        dto.setBirthDate(birthDate);
        dto.setBindingDate(bindingDate);
        dto.setDocumentType(documentType);
        dto.setPosition(position);
        dto.setSalary(salary);

        try {
            var response = inputPort.execute(dto);
            
            return presenter.prepareSuccessView(response);
            
        } catch (Exception e) {
            return presenter.prepareFailView(e.getMessage());
        }
    }
}
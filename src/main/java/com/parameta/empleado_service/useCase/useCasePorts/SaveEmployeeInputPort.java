// empleado_service/useCase/useCasePorts/SaveEmployeeInputPort.java
package com.parameta.empleado_service.useCase.useCasePorts;

import com.parameta.empleado_service.useCase.dtos.EmployeeRequestDTO;
import com.parameta.empleado_service.useCase.dtos.EmployeeResponseDTO;

public interface SaveEmployeeInputPort {
	EmployeeResponseDTO execute(EmployeeRequestDTO requestDTO);
}
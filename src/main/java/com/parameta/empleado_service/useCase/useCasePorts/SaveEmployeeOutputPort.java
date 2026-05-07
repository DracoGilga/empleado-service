// empleado_service/useCase/useCasePorts/SaveEmployeeOutputPort.java
package com.parameta.empleado_service.useCase.useCasePorts;

import com.parameta.empleado_service.domain.entities.Employee;

public interface SaveEmployeeOutputPort {
	Employee save(Employee employee);
}
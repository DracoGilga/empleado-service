// empleado_service/domain/ports/EmployeeRepository.java
package com.parameta.empleado_service.domain.ports;

import com.parameta.empleado_service.domain.entities.Employee;
import java.util.Optional;

public interface EmployeeRepository {
	/**
	 * Persists a new employee or updates an existing one.
	 * @param employee The domain entity to save.
	 * @return The saved employee with its assigned ID or updated data.
	 */
	Employee save(Employee employee);

	/**
	 * Finds an employee by their unique document number.
	 * Useful for validation before saving.
	 */
	Optional<Employee> findByDocumentNumber(String documentNumber);
}
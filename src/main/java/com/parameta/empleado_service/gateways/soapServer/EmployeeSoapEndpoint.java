// empleado_service/gateways/soapServer/EmployeeSoapEndpoint.java
package com.parameta.empleado_service.gateways.soapServer;

import com.parameta.empleado_service.domain.entities.Employee;
import com.parameta.empleado_service.domain.ports.EmployeeRepository;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class EmployeeSoapEndpoint {
	private static final String NAMESPACE_URI = "http://parameta.com/employee-soap";
	
	private final EmployeeRepository repository; 

	public EmployeeSoapEndpoint(EmployeeRepository repository) {
		this.repository = repository;
	}

	@PayloadRoot(namespace = NAMESPACE_URI, localPart = "SaveEmployeeRequest")
	@ResponsePayload
	public SaveEmployeeResponse saveEmployee(@RequestPayload SaveEmployeeRequest request) {
		Employee employee = Employee.builder()
				.firstName(request.getFirstName())
				.lastName(request.getLastName())
				.documentType(request.getDocumentType())
				.documentNumber(request.getDocumentNumber())
				.birthDate(request.getBirthDate())
				.bindingDate(request.getBindingDate())
				.position(request.getPosition())
				.salary(request.getSalary())
				.build();

		repository.save(employee);

		SaveEmployeeResponse response = new SaveEmployeeResponse();
		response.setStatus("Saved via SOAP");
		return response;
	}
}
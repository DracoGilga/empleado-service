// empleado_service/gateways/soapClient/EmployeeSoapClient.java
package com.parameta.empleado_service.gateways.soapClient; 

import com.parameta.empleado_service.domain.entities.Employee;
import com.parameta.empleado_service.useCase.useCasePorts.SaveEmployeeOutputPort;
import com.parameta.empleado_service.gateways.soapServer.SaveEmployeeRequest;
import org.springframework.ws.client.core.WebServiceTemplate;

public class EmployeeSoapClient implements SaveEmployeeOutputPort {

	private final WebServiceTemplate webServiceTemplate;

	public EmployeeSoapClient(WebServiceTemplate webServiceTemplate) {
		this.webServiceTemplate = webServiceTemplate;
	}

	@Override
	public Employee save(Employee employee) {
		SaveEmployeeRequest request = new SaveEmployeeRequest();
		request.setFirstName(employee.getFirstName());
		request.setLastName(employee.getLastName());
		request.setDocumentType(employee.getDocumentType());
		request.setDocumentNumber(employee.getDocumentNumber());
		request.setBirthDate(employee.getBirthDate()); 
		request.setBindingDate(employee.getBindingDate());
		request.setPosition(employee.getPosition());
		request.setSalary(employee.getSalary());

		webServiceTemplate.marshalSendAndReceive("http://localhost:8080/ws", request);
		return employee;
	}
}
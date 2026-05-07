// empleado_service/infrastructure/config/PersistenceConfig.java
package com.parameta.empleado_service.infrastructure.config;

import com.parameta.empleado_service.domain.ports.EmployeeRepository;
import com.parameta.empleado_service.gateways.repositoryJpa.EmployeeJpaRepository;
import com.parameta.empleado_service.gateways.soapClient.EmployeeSoapClient;
import com.parameta.empleado_service.useCase.useCasePorts.SaveEmployeeOutputPort;
import com.parameta.empleado_service.gateways.soapServer.SaveEmployeeRequest;
import com.parameta.empleado_service.gateways.soapServer.SaveEmployeeResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller; 
import org.springframework.ws.client.core.WebServiceTemplate; 

@Configuration
public class PersistenceConfig {

	@Bean
	public EmployeeRepository employeeRepository() {
		return new EmployeeJpaRepository();
	}

	@Bean
	public Jaxb2Marshaller marshaller() {
		Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
		marshaller.setClassesToBeBound(
			SaveEmployeeRequest.class, 
			SaveEmployeeResponse.class
		);
		
		return marshaller;
	}

	@Bean
	public WebServiceTemplate webServiceTemplate(Jaxb2Marshaller marshaller) {
		WebServiceTemplate template = new WebServiceTemplate();
		template.setMarshaller(marshaller);
		template.setUnmarshaller(marshaller);
		return template;
	}

	@Bean
	public SaveEmployeeOutputPort saveEmployeeOutputPort(WebServiceTemplate webServiceTemplate) {
		return new EmployeeSoapClient(webServiceTemplate);
	}
}
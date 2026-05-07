// empleado_service/infrastructure/config/UseCaseConfig.java
package com.parameta.empleado_service.infrastructure.config;

import com.parameta.empleado_service.useCase.interactors.SaveEmployeeInteractor;
import com.parameta.empleado_service.useCase.useCasePorts.SaveEmployeeInputPort;
import com.parameta.empleado_service.useCase.useCasePorts.SaveEmployeeOutputPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

	@Bean
	public SaveEmployeeInputPort saveEmployeeInputPort(SaveEmployeeOutputPort outputPort) {
		return new SaveEmployeeInteractor(outputPort);
	}
}
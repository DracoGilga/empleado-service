// empleado_service/gateways/soapServer/SaveEmployeeRequest.java
package com.parameta.empleado_service.gateways.soapServer;

import jakarta.xml.bind.annotation.*;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import lombok.Data;
import java.time.LocalDate;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
	"firstName", "lastName", "documentType", "documentNumber", 
	"birthDate", "bindingDate", "position", "salary"
})
@XmlRootElement(name = "SaveEmployeeRequest", namespace = "http://parameta.com/employee-soap")
@Data
public class SaveEmployeeRequest {
	protected String firstName;
	protected String lastName;
	protected String documentType;
	protected String documentNumber;
	@XmlJavaTypeAdapter(LocalDateAdapter.class) 
	protected LocalDate birthDate;
	@XmlJavaTypeAdapter(LocalDateAdapter.class) 
	protected LocalDate bindingDate;
	protected String position;
	protected Double salary;
}
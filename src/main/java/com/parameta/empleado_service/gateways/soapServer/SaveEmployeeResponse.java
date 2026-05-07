// empleado_service/gateways/soapServer/SaveEmployeeResponse.java
package com.parameta.empleado_service.gateways.soapServer;

import jakarta.xml.bind.annotation.*;
import lombok.Data;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"status"})
@XmlRootElement(name = "SaveEmployeeResponse", namespace = "http://parameta.com/employee-soap")
@Data
public class SaveEmployeeResponse {
	protected String status;
}
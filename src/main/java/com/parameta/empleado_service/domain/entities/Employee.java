// empleado_service/domain/entities/Employee.java
package com.parameta.empleado_service.domain.entities;

import java.time.LocalDate;
import java.time.Period;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
	private String firstName;
	private String lastName;
	private String documentType;
	private String documentNumber;
	private LocalDate birthDate;
	private LocalDate bindingDate;
	private String position;
	private Double salary;

	public boolean isOfLegalAge() {
		if (this.birthDate == null) return false;
		return Period.between(this.birthDate, LocalDate.now()).getYears() >= 18;
	}

	public String getBindingTime() {
		return calculatePeriod(this.bindingDate);
	}

	public String getCurrentAge() {
		return calculatePeriod(this.birthDate);
	}

	private String calculatePeriod(LocalDate date) {
		if (date == null) return "0 years, 0 months, 0 days";
		Period p = Period.between(date, LocalDate.now());
		return String.format("%d years, %d months and %d days", 
			p.getYears(), p.getMonths(), p.getDays());
	}
}
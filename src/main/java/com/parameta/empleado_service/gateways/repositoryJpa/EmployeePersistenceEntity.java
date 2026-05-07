// empleado_service/gateways/repositoryJpa/EmployeePersistenceEntity.java
package com.parameta.empleado_service.gateways.repositoryJpa;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "employees")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeePersistenceEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String documentType;
    
    @Column(unique = true)
    private String documentNumber;
    
    private LocalDate birthDate;
    private LocalDate bindingDate;
    private String position;
    private Double salary;
}
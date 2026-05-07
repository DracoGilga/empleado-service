// empleado_service/gateways/repositoryJpa/EmployeeJpaRepository.java
package com.parameta.empleado_service.gateways.repositoryJpa;

import com.parameta.empleado_service.domain.entities.Employee;
import com.parameta.empleado_service.domain.ports.EmployeeRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public class EmployeeJpaRepository implements EmployeeRepository {

    @PersistenceContext
    private EntityManager entityManager; 

    @Override
    @Transactional
    public Employee save(Employee employee) {
        EmployeePersistenceEntity entity = EmployeePersistenceEntity.builder()
                .firstName(employee.getFirstName())
                .lastName(employee.getLastName())
                .documentType(employee.getDocumentType())
                .documentNumber(employee.getDocumentNumber())
                .birthDate(employee.getBirthDate())
                .bindingDate(employee.getBindingDate())
                .position(employee.getPosition())
                .salary(employee.getSalary())
                .build();

        entityManager.persist(entity);
        
        return employee;
    }

    @Override
    public Optional<Employee> findByDocumentNumber(String documentNumber) {
        try {
            TypedQuery<EmployeePersistenceEntity> query = entityManager.createQuery(
                "SELECT e FROM EmployeePersistenceEntity e WHERE e.documentNumber = :doc", 
                EmployeePersistenceEntity.class);
            query.setParameter("doc", documentNumber);
            
            EmployeePersistenceEntity entity = query.getSingleResult();
            
            return Optional.of(Employee.builder()
                    .firstName(entity.getFirstName())
                    .lastName(entity.getLastName())
                    .documentNumber(entity.getDocumentNumber())
                    .birthDate(entity.getBirthDate())
                    .bindingDate(entity.getBindingDate())
                    .build());
        } catch (Exception e) {
            return Optional.empty();
        }
    }
}
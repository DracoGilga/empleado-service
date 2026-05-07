package com.parameta.empleado_service.gateways.repositoryJpa;

import com.parameta.empleado_service.domain.entities.Employee;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.Import;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@Import(EmployeeJpaRepository.class)
class EmployeeJpaRepositoryTest {

    @Autowired
    private EmployeeJpaRepository repository;

    @Autowired
    private TestEntityManager testEntityManager;

    @Test
    @DisplayName("Debería persistir un empleado correctamente usando el EntityManager")
    void shouldSaveEmployee() {
        // Arrange
        Employee employee = Employee.builder()
                .firstName("Juan")
                .lastName("Perez")
                .documentType("CC")
                .documentNumber("888777")
                .birthDate(LocalDate.of(1990, 5, 10))
                .bindingDate(LocalDate.now())
                .position("Analista")
                .salary(3500.0)
                .build();

        // Act
        repository.save(employee);
        testEntityManager.flush(); 

        // Assert
        EmployeePersistenceEntity entity = testEntityManager.getEntityManager()
                .createQuery("SELECT e FROM EmployeePersistenceEntity e WHERE e.documentNumber = :doc", EmployeePersistenceEntity.class)
                .setParameter("doc", "888777")
                .getSingleResult();

        assertNotNull(entity);
        assertEquals("Juan", entity.getFirstName());
        assertEquals(3500.0, entity.getSalary());
    }

    @Test
    @DisplayName("Debería encontrar un empleado por su número de documento")
    void shouldFindEmployeeByDocument() {
        // Arrange
        EmployeePersistenceEntity entity = EmployeePersistenceEntity.builder()
                .firstName("Maria")
                .lastName("Lopez")
                .documentNumber("555444")
                .birthDate(LocalDate.of(1992, 8, 20))
                .bindingDate(LocalDate.of(2021, 1, 1))
                .build();
        testEntityManager.persistAndFlush(entity);

        // Act
        Optional<Employee> found = repository.findByDocumentNumber("555444");

        // Assert
        assertTrue(found.isPresent());
        assertEquals("Maria", found.get().getFirstName());
    }

    @Test
    @DisplayName("Debería retornar Optional vacío si el documento no existe")
    void shouldReturnEmptyWhenDocumentDoesNotExist() {
        // Act
        Optional<Employee> found = repository.findByDocumentNumber("non-existent");

        // Assert
        assertFalse(found.isPresent());
    }
}
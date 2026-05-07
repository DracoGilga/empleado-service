# EMPLEADO-SERVICE (PRUEBA TÉCNICA PARAMETA S.A.S)
## DESCRIPCIÓN:
Este proyecto es una solución backend desarrollada para la prueba técnica de Parameta S.A.S. Consiste en un microservicio para la gestión de empleados, realizando validaciones de mayoría de edad y cálculos de tiempo de vinculación (años, meses, días) antes de persistir la  información y enviarla a un servicio SOAP.

## ARQUITECTURA SELECCIONADA
Se ha implementado CLEAN ARCHITECTURE.

##  REQUISITOS TÉCNICOS
- Java Version: JDK 17 (Amazon Corretto o similar)
- Motor de Base de Datos: MySQL 8.0
- Gestión de Dependencias: Gradle
- Contenedores: Docker y Docker Compose

## CÓMO EJECUTAR EL PROYECTO
El proyecto está configurado para levantarse íntegramente (App + DB) 
usando Docker Compose.

Pasos:
1. Asegúrese de estar en la raíz del proyecto.
2. Construya el artefacto (opcional si el Dockerfile lo hace):
   ./gradlew bootJar
3. Levante los contenedores:
   docker-compose up --build


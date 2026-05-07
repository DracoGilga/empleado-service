package com.parameta.empleado_service.infrastructure.config.exceptions;

import com.parameta.empleado_service.useCase.dtos.ErrorResponse;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ErrorResponse> handleDuplicateEntry(DataIntegrityViolationException ex) {
		return buildErrorResponse(
				"ERR-001",
				"No se pudo completar el registro.",
				"El número de documento ingresado ya existe en el sistema.",
				HttpStatus.CONFLICT
		);
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ErrorResponse> handleBusinessLogic(IllegalArgumentException ex) {
		return buildErrorResponse(
				"ERR-002",
				"Validación fallida.",
				ex.getMessage(),
				HttpStatus.BAD_REQUEST
		);
	}

	@ExceptionHandler(MissingServletRequestParameterException.class)
	public ResponseEntity<ErrorResponse> handleMissingParams(MissingServletRequestParameterException ex) {
		return buildErrorResponse(
				"ERR-003",
				"Faltan parámetros obligatorios.",
				"El parámetro '" + ex.getParameterName() + "' es requerido.",
				HttpStatus.BAD_REQUEST
		);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleAll(Exception ex) {
		System.err.println("Error capturado: " + ex.getMessage());

		if (ex.getMessage() != null && ex.getMessage().contains("Duplicate entry")) {
			return handleDuplicateEntry(null);
		}

		return buildErrorResponse(
				"ERR-999",
				"No se pudo procesar la solicitud.",
				"Ocurrió un error interno al intentar procesar la operación. Por favor intente más tarde.",
				HttpStatus.INTERNAL_SERVER_ERROR
		);
	}

	private ResponseEntity<ErrorResponse> buildErrorResponse(String code, String message, String details, HttpStatus status) {
		ErrorResponse error = ErrorResponse.builder()
				.code(code)
				.message(message)
				.details(details)
				.build();
		return new ResponseEntity<>(error, status);
	}
}
package com.ocr.employeeservice.shared.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ocr.employeeservice.domain.model.Gender;

public record EmployeeResponse(Long id, String firstName, String middleName, String lastName, String maternalLastName,
		Integer age, Gender gender,

		@JsonFormat(pattern = "dd-MM-yyyy") LocalDate birthDate,

		String position, LocalDateTime createdAt, Boolean active) {

}

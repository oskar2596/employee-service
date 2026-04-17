package com.ocr.employeeservice.shared.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ocr.employeeservice.domain.model.Gender;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public record EmployeeUpdateRequest(
		@Schema(example = "Oscar") @Size(max = 100, message = "firstName must not exceed 100 characters") String firstName,

		@Schema(example = "Antonio") @Size(max = 100, message = "middleName must not exceed 100 characters") String middleName,

		@Schema(example = "Castro") @Size(max = 100, message = "lastName must not exceed 100 characters") String lastName,

		@Schema(example = "Rosales") @Size(max = 100, message = "maternalLastName must not exceed 100 characters") String maternalLastName,

		@Schema(example = "29") @Min(value = 1, message = "age must be greater than 0") @Max(value = 120, message = "age must be less than or equal to 120") Integer age,

		@Schema(example = "M", allowableValues = {
				"M", "F", "OTHER" }) Gender gender,

		@Schema(example = "10-10-1996") @JsonFormat(pattern = "dd-MM-yyyy") LocalDate birthDate,

		@Schema(example = "Senior Java Developer") @Size(max = 150, message = "position must not exceed 150 characters") String position,

		@Schema(example = "true") Boolean active){

}

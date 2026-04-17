package com.ocr.employeeservice.shared.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ocr.employeeservice.domain.model.Gender;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record EmployeeRequest(
		@Schema(example = "Oscar") @NotBlank(message = "firstName is required") @Size(max = 100, message = "firstName must not exceed 100 characters") String firstName,

		@Schema(example = "Antonio") @Size(max = 100, message = "middleName must not exceed 100 characters") String middleName,

		@Schema(example = "Castro") @NotBlank(message = "lastName is required") @Size(max = 100, message = "lastName must not exceed 100 characters") String lastName,

		@Schema(example = "Rosales") @Size(max = 100, message = "maternalLastName must not exceed 100 characters") String maternalLastName,

		@Schema(example = "28") @NotNull(message = "age is required") @Min(value = 1, message = "age must be greater than 0") @Max(value = 120, message = "age must be less than or equal to 120") Integer age,

		@Schema(example = "M", allowableValues = {
				"M", "F", "OTHER" }) @NotNull(message = "gender is required") Gender gender,

		@Schema(example = "10-10-1996") @NotNull(message = "birthDate is required") @JsonFormat(pattern = "dd-MM-yyyy") LocalDate birthDate,

		@Schema(example = "Backend Developer") @NotBlank(message = "position is required") @Size(max = 150, message = "position must not exceed 150 characters") String position,

		@Schema(example = "true") Boolean active){

}

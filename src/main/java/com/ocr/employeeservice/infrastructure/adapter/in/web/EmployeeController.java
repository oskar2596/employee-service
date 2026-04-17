package com.ocr.employeeservice.infrastructure.adapter.in.web;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.ocr.employeeservice.application.port.in.EmployeeUseCase;
import com.ocr.employeeservice.shared.dto.EmployeeRequest;
import com.ocr.employeeservice.shared.dto.EmployeeResponse;
import com.ocr.employeeservice.shared.dto.EmployeeUpdateRequest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
@Validated
public class EmployeeController {

	private final EmployeeUseCase employeeUseCase;

	@Operation(summary = "Get all employees with pagination")
	@GetMapping
	public Page<EmployeeResponse> getAllEmployees(
			@Parameter(description = "Pagination parameters") @PageableDefault(page = 0, size = 10, sort = "id") Pageable pageable) {
		return employeeUseCase.getAllEmployees(pageable);
	}

	@Operation(summary = "Get employee by ID")
	@GetMapping("/{id}")
	public EmployeeResponse getEmployeeById(@PathVariable Long id) {
		return employeeUseCase.getEmployeeById(id);
	}

	@Operation(summary = "Create one or multiple employees")
	@PostMapping
	@ResponseStatus(code = HttpStatus.CREATED)
	public List<EmployeeResponse> createEmployees(@Valid @RequestBody List<@Valid EmployeeRequest> requests) {
		return employeeUseCase.createEmployees(requests);
	}

	@Operation(summary = "Update employee")
	@PutMapping("/{id}")
	public EmployeeResponse updateEmployee(@PathVariable Long id, @Valid @RequestBody EmployeeUpdateRequest request) {
		return employeeUseCase.updateEmployee(id, request);
	}

	@Operation(summary = "Logical delete an employee")
	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteEmployee(@PathVariable Long id) {
		employeeUseCase.deleteEmployee(id);
	}

	@Operation(summary = "Search employees by name")
	@GetMapping("/search")
	public List<EmployeeResponse> searchEmployees(@RequestParam @NotBlank String name) {
		return employeeUseCase.searchEmployeesByName(name);
	}
}

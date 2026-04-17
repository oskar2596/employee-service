package com.ocr.employeeservice.application.port.in;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.ocr.employeeservice.shared.dto.EmployeeRequest;
import com.ocr.employeeservice.shared.dto.EmployeeResponse;
import com.ocr.employeeservice.shared.dto.EmployeeUpdateRequest;

public interface EmployeeUseCase {
	
	Page<EmployeeResponse> getAllEmployees(Pageable pageable);
	
	EmployeeResponse getEmployeeById(Long id);
	
	List<EmployeeResponse> createEmployees(List<EmployeeRequest> requests);
	
	EmployeeResponse updateEmployee(Long id, EmployeeUpdateRequest request);
	
	void deleteEmployee(Long id);
	
	List<EmployeeResponse> searchEmployeesByName(String name);
	
	

}

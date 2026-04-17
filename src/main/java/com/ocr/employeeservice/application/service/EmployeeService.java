package com.ocr.employeeservice.application.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.ocr.employeeservice.application.port.in.EmployeeUseCase;
import com.ocr.employeeservice.application.port.out.EmployeeRepositoryPort;
import com.ocr.employeeservice.domain.exception.EmployeeNotFoundException;
import com.ocr.employeeservice.infrastructure.adapter.out.persistence.EmployeeEntity;
import com.ocr.employeeservice.shared.dto.EmployeeRequest;
import com.ocr.employeeservice.shared.dto.EmployeeResponse;
import com.ocr.employeeservice.shared.dto.EmployeeUpdateRequest;
import com.ocr.employeeservice.shared.mapper.EmployeeMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeService implements EmployeeUseCase {
	
	private final EmployeeRepositoryPort employeeRepositoryPort;
	private final EmployeeMapper employeeMapper;
	
	@Override
	public Page<EmployeeResponse> getAllEmployees(Pageable pageable) {
		log.info("Get employees by ID: page={}, size={}", pageable.getPageNumber(), pageable.getPageSize());
        return employeeRepositoryPort.findAll(pageable)
                .map(employeeMapper::toResponse);
	}
	@Override
	public EmployeeResponse getEmployeeById(Long id) {
		log.info("Get employee by ID: {}", id);
        EmployeeEntity entity = employeeRepositoryPort.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
        return employeeMapper.toResponse(entity);
	}
	@Override
	public List<EmployeeResponse> createEmployees(List<EmployeeRequest> requests) {
		log.info("Creating {} employee(s)", requests.size());

        List<EmployeeEntity> employees = requests.stream()
                .map(employeeMapper::toEntity)
                .toList();

        return employeeRepositoryPort.saveAll(employees)
                .stream()
                .map(employeeMapper::toResponse)
                .toList();
	}
	@Override
	public EmployeeResponse updateEmployee(Long id, EmployeeUpdateRequest request) {
		log.info("Update employee with id: {}", id);

        EmployeeEntity employee = employeeRepositoryPort.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));

        if (request.firstName() != null) employee.setFirstName(request.firstName());
        if (request.middleName() != null) employee.setMiddleName(request.middleName());
        if (request.lastName() != null) employee.setLastName(request.lastName());
        if (request.maternalLastName() != null) employee.setMaternalLastName(request.maternalLastName());
        if (request.age() != null) employee.setAge(request.age());
        if (request.gender() != null) employee.setGender(request.gender());
        if (request.birthDate() != null) employee.setBirthDate(request.birthDate());
        if (request.position() != null) employee.setPosition(request.position());
        if (request.active() != null) employee.setActive(request.active());

        return employeeMapper.toResponse(employeeRepositoryPort.save(employee));
	}
	@Override
	public void deleteEmployee(Long id) {
		log.info("Delete for employee with id: {}", id);

        EmployeeEntity employee = employeeRepositoryPort.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));

        employee.setActive(Boolean.FALSE);
        employeeRepositoryPort.save(employee);
		
	}
	@Override
	public List<EmployeeResponse> searchEmployeesByName(String name) {
		log.info("Searching employees by name: {}", name);
        return employeeRepositoryPort.searchByName(name)
                .stream()
                .map(employeeMapper::toResponse)
                .toList();
	}
	
	
}

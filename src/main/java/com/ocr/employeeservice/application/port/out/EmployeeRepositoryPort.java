package com.ocr.employeeservice.application.port.out;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.ocr.employeeservice.infrastructure.adapter.out.persistence.EmployeeEntity;

public interface EmployeeRepositoryPort {
	
	Page<EmployeeEntity> findAll(Pageable pageable);
	
	Optional<EmployeeEntity> findById(Long id);
	
	List<EmployeeEntity> saveAll(List<EmployeeEntity>employees);
	
	EmployeeEntity save(EmployeeEntity employee);
	
	List<EmployeeEntity> searchByName(String name);
}

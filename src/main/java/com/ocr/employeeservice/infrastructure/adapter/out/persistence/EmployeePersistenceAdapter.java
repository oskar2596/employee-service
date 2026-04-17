package com.ocr.employeeservice.infrastructure.adapter.out.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import com.ocr.employeeservice.application.port.out.EmployeeRepositoryPort;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class EmployeePersistenceAdapter implements EmployeeRepositoryPort  {
	
	private final EmployeeJpaRepository employeeJpaRepository;
	
	@Override
	public Page<EmployeeEntity> findAll(Pageable pageable) {
		// TODO Auto-generated method stub
		return employeeJpaRepository.findAllByActiveTrue(pageable);
	}

	@Override
	public Optional<EmployeeEntity> findById(Long id) {
		// TODO Auto-generated method stub
		return employeeJpaRepository.findById(id);
	}

	@Override
	public List<EmployeeEntity> saveAll(List<EmployeeEntity> employees) {
		// TODO Auto-generated method stub
		return employeeJpaRepository.saveAll(employees);
	}

	@Override
	public EmployeeEntity save(EmployeeEntity employee) {
		// TODO Auto-generated method stub
		return employeeJpaRepository.save(employee);
	}

	@Override
	public List<EmployeeEntity> searchByName(String name) {
		// TODO Auto-generated method stub
		return employeeJpaRepository.findByActiveTrueAndFirstNameContainingIgnoreCaseOrMiddleNameContainingIgnoreCase(name, name);
	}

}

package com.ocr.employeeservice.infrastructure.adapter.out.persistence;


import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeJpaRepository extends JpaRepository<EmployeeEntity, Long> {
	 List<EmployeeEntity> findByActiveTrueAndFirstNameContainingIgnoreCaseOrMiddleNameContainingIgnoreCase(
	            String firstName,
	            String middleName
	    );
	 
	 Page<EmployeeEntity> findAllByActiveTrue(Pageable pageable);
}

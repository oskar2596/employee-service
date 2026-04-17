package com.ocr.employeeservice.shared.mapper;

import org.springframework.stereotype.Component;

import com.ocr.employeeservice.infrastructure.adapter.out.persistence.EmployeeEntity;
import com.ocr.employeeservice.shared.dto.EmployeeRequest;
import com.ocr.employeeservice.shared.dto.EmployeeResponse;

@Component
public class EmployeeMapper {
	public EmployeeEntity toEntity(EmployeeRequest request) {
		return EmployeeEntity.builder().firstName(request.firstName()).middleName(request.middleName())
				.lastName(request.lastName()).maternalLastName(request.maternalLastName()).age(request.age())
				.gender(request.gender()).birthDate(request.birthDate()).position(request.position())
				.active(request.active()).build();
	}

	public EmployeeResponse toResponse(EmployeeEntity entity) {
		return new EmployeeResponse(entity.getId(), entity.getFirstName(), entity.getMiddleName(), entity.getLastName(),
				entity.getMaternalLastName(), entity.getAge(), entity.getGender(), entity.getBirthDate(),
				entity.getPosition(), entity.getCreatedAt(), entity.getActive());
	}
}

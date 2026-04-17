package com.ocr.employeeservice.application.service;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;

import com.ocr.employeeservice.application.port.out.EmployeeRepositoryPort;
import com.ocr.employeeservice.domain.exception.EmployeeNotFoundException;
import com.ocr.employeeservice.domain.model.Gender;
import com.ocr.employeeservice.infrastructure.adapter.out.persistence.EmployeeEntity;
import com.ocr.employeeservice.shared.dto.EmployeeRequest;
import com.ocr.employeeservice.shared.dto.EmployeeResponse;
import com.ocr.employeeservice.shared.dto.EmployeeUpdateRequest;
import com.ocr.employeeservice.shared.mapper.EmployeeMapper;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepositoryPort employeeRepositoryPort;

    @Mock
    private EmployeeMapper employeeMapper;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void testReturnPagedEmployees() {
        Pageable pageable = PageRequest.of(0, 10, Sort.by("id"));

        EmployeeEntity entity = EmployeeEntity.builder()
                .id(1L)
                .firstName("Oscar")
                .lastName("Castro")
                .age(28)
                .gender(Gender.M)
                .birthDate(LocalDate.of(1996, 10, 10))
                .position("Backend Developer")
                .createdAt(LocalDateTime.now())
                .active(true)
                .build();

        EmployeeResponse response = new EmployeeResponse(
                1L, "Oscar", null, "Castro", null, 28, Gender.M,
                LocalDate.of(1996, 10, 10), "Backend Developer", entity.getCreatedAt(), true
        );

        Page<EmployeeEntity> page = new PageImpl<>(List.of(entity), pageable, 1);

        when(employeeRepositoryPort.findAll(pageable)).thenReturn(page);
        when(employeeMapper.toResponse(entity)).thenReturn(response);

        Page<EmployeeResponse> result = employeeService.getAllEmployees(pageable);

        assertEquals(1, result.getTotalElements());
        assertEquals("Oscar", result.getContent().get(0).firstName());
    }

    @Test
    void testReturnEmployeeById() {
        EmployeeEntity entity = EmployeeEntity.builder()
                .id(1L)
                .firstName("Oscar")
                .lastName("Castro")
                .age(28)
                .gender(Gender.M)
                .birthDate(LocalDate.of(1996, 10, 10))
                .position("Backend Developer")
                .createdAt(LocalDateTime.now())
                .active(true)
                .build();

        EmployeeResponse response = new EmployeeResponse(
                1L, "Oscar", null, "Castro", null, 28, Gender.M,
                LocalDate.of(1996, 10, 10), "Backend Developer", entity.getCreatedAt(), true
        );

        when(employeeRepositoryPort.findById(1L)).thenReturn(Optional.of(entity));
        when(employeeMapper.toResponse(entity)).thenReturn(response);

        EmployeeResponse result = employeeService.getEmployeeById(1L);

        assertNotNull(result);
        assertEquals("Oscar", result.firstName());
    }

    @Test
    void testThrowWhenEmployeeNotFound() {
        when(employeeRepositoryPort.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EmployeeNotFoundException.class, () -> employeeService.getEmployeeById(99L));
    }

    @Test
    void testCreateEmployees() {
        EmployeeRequest request = new EmployeeRequest(
                "Oscar", "Antonio", "Castro", "Rosales", 28,
                Gender.M, LocalDate.of(1996, 10, 10), "Backend Developer", true
        );

        EmployeeEntity entity = EmployeeEntity.builder()
                .firstName("Oscar")
                .middleName("Antonio")
                .lastName("Castro")
                .maternalLastName("Rosales")
                .age(28)
                .gender(Gender.M)
                .birthDate(LocalDate.of(1996, 10, 10))
                .position("Backend Developer")
                .active(true)
                .build();

        EmployeeEntity saved = EmployeeEntity.builder()
                .id(1L)
                .firstName("Oscar")
                .middleName("Antonio")
                .lastName("Castro")
                .maternalLastName("Rosales")
                .age(28)
                .gender(Gender.M)
                .birthDate(LocalDate.of(1996, 10, 10))
                .position("Backend Developer")
                .createdAt(LocalDateTime.now())
                .active(true)
                .build();

        EmployeeResponse response = new EmployeeResponse(
                1L, "Oscar", "Antonio", "Castro", "Rosales", 28, Gender.M,
                LocalDate.of(1996, 10, 10), "Backend Developer", saved.getCreatedAt(), true
        );

        when(employeeMapper.toEntity(request)).thenReturn(entity);
        when(employeeRepositoryPort.saveAll(List.of(entity))).thenReturn(List.of(saved));
        when(employeeMapper.toResponse(saved)).thenReturn(response);

        List<EmployeeResponse> result = employeeService.createEmployees(List.of(request));

        assertEquals(1, result.size());
        assertEquals("Oscar", result.get(0).firstName());
    }

    @Test
    void testUpdateEmployee() {
        EmployeeEntity entity = EmployeeEntity.builder()
                .id(1L)
                .firstName("Oscar")
                .lastName("Castro")
                .age(28)
                .gender(Gender.M)
                .birthDate(LocalDate.of(1996, 10, 10))
                .position("Backend Developer")
                .createdAt(LocalDateTime.now())
                .active(true)
                .build();

        EmployeeUpdateRequest request = new EmployeeUpdateRequest(
                null, null, null, null, null, null, null, "Senior Java Developer", true
        );

        EmployeeResponse response = new EmployeeResponse(
                1L, "Oscar", null, "Castro", null, 28, Gender.M,
                LocalDate.of(1996, 10, 10), "Senior Java Developer", entity.getCreatedAt(), true
        );

        when(employeeRepositoryPort.findById(1L)).thenReturn(Optional.of(entity));
        when(employeeRepositoryPort.save(any(EmployeeEntity.class))).thenReturn(entity);
        when(employeeMapper.toResponse(any(EmployeeEntity.class))).thenReturn(response);

        EmployeeResponse result = employeeService.updateEmployee(1L, request);

        assertEquals("Senior Java Developer", result.position());
        assertTrue(result.active());
    }

    @Test
    void testLogicalDeleteEmployee() {
        EmployeeEntity entity = EmployeeEntity.builder()
                .id(1L)
                .firstName("Oscar")
                .active(true)
                .build();

        when(employeeRepositoryPort.findById(1L)).thenReturn(Optional.of(entity));

        employeeService.deleteEmployee(1L);

        assertFalse(entity.getActive());
        verify(employeeRepositoryPort).save(entity);
    }

    @Test
    void testSearchEmployeesByName() {
        EmployeeEntity entity = EmployeeEntity.builder()
                .id(1L)
                .firstName("Oscar")
                .lastName("Castro")
                .age(28)
                .gender(Gender.M)
                .birthDate(LocalDate.of(1996, 10, 10))
                .position("Backend Developer")
                .createdAt(LocalDateTime.now())
                .active(true)
                .build();

        EmployeeResponse response = new EmployeeResponse(
                1L, "Oscar", null, "Castro", null, 28, Gender.M,
                LocalDate.of(1996, 10, 10), "Backend Developer", entity.getCreatedAt(), true
        );

        when(employeeRepositoryPort.searchByName("Oscar")).thenReturn(List.of(entity));
        when(employeeMapper.toResponse(entity)).thenReturn(response);

        List<EmployeeResponse> result = employeeService.searchEmployeesByName("Oscar");

        assertEquals(1, result.size());
        assertEquals("Oscar", result.get(0).firstName());
    }
}

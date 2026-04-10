package com.ebunoluwa.portal.employee.application.service;

import com.ebunoluwa.portal.employee.application.dto.event.EmployeeCreatedEvent;
import com.ebunoluwa.portal.employee.application.dto.request.EmployeeUpdateRequest;
import com.ebunoluwa.portal.employee.application.dto.response.EmployeeResponse;
import com.ebunoluwa.portal.employee.application.dto.response.EmployeeSummaryResponse;
import com.ebunoluwa.portal.employee.application.mapper.EmployeeMapper;
import com.ebunoluwa.portal.employee.domain.model.Department;
import com.ebunoluwa.portal.employee.domain.model.Employee;
import com.ebunoluwa.portal.employee.infrastructure.persistence.DepartmentRepository;
import com.ebunoluwa.portal.employee.infrastructure.persistence.EmployeeRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final EmployeeMapper employeeMapper;
    private final KafkaTemplate<String, EmployeeCreatedEvent> kafkaTemplate;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository,
                               DepartmentRepository departmentRepository,
                               EmployeeMapper employeeMapper,
                               KafkaTemplate<String, EmployeeCreatedEvent> kafkaTemplate) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.employeeMapper = employeeMapper;
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public EmployeeResponse createEmployee(EmployeeUpdateRequest request) {
        if (employeeRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Employee with email already exists");
        }

        Department department = departmentRepository.findById(request.departmentId())
                .orElseThrow(() -> new IllegalArgumentException("Department not found"));

        Employee employee = employeeMapper.toEntity(request);
        employee.setDepartment(department);

        Employee savedEmployee = employeeRepository.save(employee);

        // Publish event
        EmployeeCreatedEvent event = new EmployeeCreatedEvent(
                savedEmployee.getId(),
                savedEmployee.getFirstName(),
                savedEmployee.getLastName(),
                savedEmployee.getEmail(),
                LocalDateTime.now()
        );
        kafkaTemplate.send("employee-events", event);

        return employeeMapper.toResponse(savedEmployee);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<EmployeeResponse> getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .map(employeeMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeSummaryResponse> getAllEmployees() {
        return employeeRepository.findAll().stream()
                .map(employeeMapper::toSummaryResponse)
                .toList();
    }

    @Override
    public EmployeeResponse updateEmployee(Long id, EmployeeUpdateRequest request) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        if (!employee.getEmail().equals(request.email()) &&
            employeeRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email already in use");
        }

        Department department = departmentRepository.findById(request.departmentId())
                .orElseThrow(() -> new IllegalArgumentException("Department not found"));

        employee.setFirstName(request.firstName());
        employee.setLastName(request.lastName());
        employee.setEmail(request.email());
        employee.setPhoneNumber(request.phoneNumber());
        employee.setHireDate(request.hireDate());
        employee.setDepartment(department);
        employee.setSalary(request.salary());

        Employee updatedEmployee = employeeRepository.save(employee);
        return employeeMapper.toResponse(updatedEmployee);
    }

    @Override
    public void deleteEmployee(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new RuntimeException("Employee not found");
        }
        employeeRepository.deleteById(id);
    }
}
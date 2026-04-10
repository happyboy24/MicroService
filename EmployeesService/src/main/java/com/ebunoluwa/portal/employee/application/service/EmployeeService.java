package com.ebunoluwa.portal.employee.application.service;

import com.ebunoluwa.portal.employee.application.dto.request.EmployeeUpdateRequest;
import com.ebunoluwa.portal.employee.application.dto.response.EmployeeResponse;
import com.ebunoluwa.portal.employee.application.dto.response.EmployeeSummaryResponse;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {

    EmployeeResponse createEmployee(EmployeeUpdateRequest request);

    Optional<EmployeeResponse> getEmployeeById(Long id);

    List<EmployeeSummaryResponse> getAllEmployees();

    EmployeeResponse updateEmployee(Long id, EmployeeUpdateRequest request);

    void deleteEmployee(Long id);
}
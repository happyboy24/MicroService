package com.ebunoluwa.portal.employee.application.dto.response;

import java.time.LocalDate;

public record EmployeeResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        LocalDate hireDate,
        DepartmentResponse department,
        Double salary
) {}
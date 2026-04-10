package com.ebunoluwa.portal.employee.application.dto.response;

public record EmployeeSummaryResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String departmentName
) {}
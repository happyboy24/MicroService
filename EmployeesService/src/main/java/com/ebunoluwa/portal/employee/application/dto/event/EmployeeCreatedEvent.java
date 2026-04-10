package com.ebunoluwa.portal.employee.application.dto.event;

import java.time.LocalDateTime;

public record EmployeeCreatedEvent(
        Long employeeId,
        String firstName,
        String lastName,
        String email,
        LocalDateTime createdAt
) {}
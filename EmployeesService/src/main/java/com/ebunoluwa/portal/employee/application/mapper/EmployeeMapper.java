package com.ebunoluwa.portal.employee.application.mapper;

import com.ebunoluwa.portal.employee.application.dto.request.EmployeeUpdateRequest;
import com.ebunoluwa.portal.employee.application.dto.response.DepartmentResponse;
import com.ebunoluwa.portal.employee.application.dto.response.EmployeeResponse;
import com.ebunoluwa.portal.employee.application.dto.response.EmployeeSummaryResponse;
import com.ebunoluwa.portal.employee.domain.model.Department;
import com.ebunoluwa.portal.employee.domain.model.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    EmployeeResponse toResponse(Employee employee);

    @Mapping(target = "department", ignore = true)
    Employee toEntity(EmployeeUpdateRequest request);

    DepartmentResponse toResponse(Department department);

    @Mapping(target = "departmentName", source = "department.name")
    EmployeeSummaryResponse toSummaryResponse(Employee employee);
}
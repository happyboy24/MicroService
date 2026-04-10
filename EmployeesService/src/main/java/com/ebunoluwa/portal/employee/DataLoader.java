package com.ebunoluwa.portal.employee;

import com.ebunoluwa.portal.employee.domain.model.Department;
import com.ebunoluwa.portal.employee.domain.model.Employee;
import com.ebunoluwa.portal.employee.infrastructure.persistence.DepartmentRepository;
import com.ebunoluwa.portal.employee.infrastructure.persistence.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataLoader implements CommandLineRunner {

    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    public DataLoader(DepartmentRepository departmentRepository, EmployeeRepository employeeRepository) {
        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (departmentRepository.count() == 0) {
            Department engineering = new Department("Engineering", "Software development department");
            Department hr = new Department("Human Resources", "HR department");
            Department finance = new Department("Finance", "Finance department");

            departmentRepository.save(engineering);
            departmentRepository.save(hr);
            departmentRepository.save(finance);

            Employee emp1 = new Employee("John", "Doe", "john.doe@example.com", "123-456-7890", LocalDate.of(2020, 1, 15), engineering, 75000.0);
            Employee emp2 = new Employee("Jane", "Smith", "jane.smith@example.com", "123-456-7891", LocalDate.of(2019, 3, 20), hr, 65000.0);
            Employee emp3 = new Employee("Bob", "Johnson", "bob.johnson@example.com", "123-456-7892", LocalDate.of(2021, 5, 10), finance, 70000.0);

            employeeRepository.save(emp1);
            employeeRepository.save(emp2);
            employeeRepository.save(emp3);
        }
    }
}
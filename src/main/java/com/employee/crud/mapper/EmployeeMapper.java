package com.employee.crud.mapper;

import com.employee.crud.dto.EmployeeDTO;
import com.employee.crud.entities.Employee;
import org.springframework.context.annotation.Configuration;
import java.util.function.Function;

@Configuration
public class EmployeeMapper implements Function<Employee, EmployeeDTO> {
    @Override
    public EmployeeDTO apply(Employee employee) {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setEmail(employee.getEmail());
        dto.setFirst_name(employee.getFirstName());
        dto.setLast_name(employee.getLastName());
        dto.setSalary(employee.getSalary());
        return dto;
    }
}

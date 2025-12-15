package com.employee.crud.services;

import com.employee.crud.entities.Employee;

import java.util.List;
import java.util.Map;

public interface EmployeeService {

    Object saveEmployee(Map<String, Object> params);
    Object getEmployee(Integer id);
    void deleteEmployee(Integer id);
    public List<Employee> getAll();

}

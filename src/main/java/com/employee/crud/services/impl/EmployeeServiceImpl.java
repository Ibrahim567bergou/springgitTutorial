package com.employee.crud.services.impl;

import com.employee.crud.entities.Employee;
import com.employee.crud.exceptions.ObjectNotFoundException;
import com.employee.crud.mapper.EmployeeMapper;
import com.employee.crud.repository.EmployeeRepository;
import com.employee.crud.services.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    @Override
    public Object saveEmployee(Map<String, Object> params) {
        Integer reference = (Integer) params.get("reference");
        String firstName = (String) params.get("first_name");
        String lastName = (String) params.get("last_name");
        String email = (String) params.get("email");
        BigDecimal salary = (BigDecimal) params.get("salary");
        Employee employee;
        if(reference != null){
            employee = this.get(reference);
        }else{
            employee = new Employee();
        }
        if(firstName != null){
            employee.setFirstName(firstName);
        }if(lastName != null){
            employee.setLastName(lastName);
        }if(email != null){
            employee.setEmail(email);
        }if(salary != null){
            employee.setSalary(salary);
        }
        return employeeRepository.save(employee);
    }

    @Override
    public Object getEmployee(Integer id) {
        return employeeMapper.apply(this.get(id));
    }

    @Override
    public void deleteEmployee(Integer id) {
        employeeRepository.delete(this.get(id));

    }

    @Override
    public List<Employee> getAll() {
        return employeeRepository.findAll();
    }

    private Employee get(Integer id){
        return employeeRepository.findById(id).orElseThrow(
                ()-> new ObjectNotFoundException("Employee", id)
        );
    }

}

package com.employee.crud.web;


import com.employee.crud.constant.RESPONSE;
import com.employee.crud.entities.Employee;
import com.employee.crud.repository.EmployeeRepository;
import com.employee.crud.services.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;


@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("api/")
@AllArgsConstructor
public class EmployeeController {

    private final  EmployeeService employeeService;
    private final EmployeeRepository employeeRepository;

    @PostMapping("save")
    public ResponseEntity<?> getEmployee(
            @RequestParam(value = "reference", required = false) Integer reference,
            @RequestParam(value = "first_name", required = false) String FirstName,
            @RequestParam(value = "last_name", required = false) String LastName,
            @RequestParam(value = "email", required = false) String Email,
            @RequestParam(value = "salary", required = false) BigDecimal salary)
    {
        Map<String, Object> param = new HashMap<>();
        param.put("reference", reference);
        param.put("first_name", FirstName);
        param.put("last_name", LastName);
        param.put("email", Email);
        param.put("salary", salary);
        return RESPONSE.RESPONSE_DATA(employeeService.saveEmployee(param));
    }

    @DeleteMapping("delete")
    public ResponseEntity<?> deleteEmployee(@RequestParam Integer reference)
    {employeeService.deleteEmployee(this.getEmployee(reference).getId());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("getAll")
    public ResponseEntity<?> getAll(){
        return RESPONSE.RESPONSE_DATA(employeeService.getAll());
    }

    private Employee getEmployee(Integer reference){
        return employeeRepository.findById(reference).orElseThrow(null);
    }
}

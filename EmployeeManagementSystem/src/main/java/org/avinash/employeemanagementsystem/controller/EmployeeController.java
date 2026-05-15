package org.avinash.employeemanagementsystem.controller;

import jakarta.validation.Valid;
import org.avinash.employeemanagementsystem.dto.EmployeeDTO;
import org.avinash.employeemanagementsystem.model.Employee;
import org.avinash.employeemanagementsystem.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class EmployeeController {

    private EmployeeService employeeService;
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/employee/{id}")
    public Employee findById(@PathVariable String id){
        return employeeService.findById(id);
    }

    @PostMapping("/employee")
    public String createEmployee(@Valid @RequestBody Employee employee){
        return employeeService.createEmployee(employee);
    }

    @PutMapping("/employee/{id}")
    public String updateEmployee(@Valid @RequestBody EmployeeDTO employeeDTO, @PathVariable String id){
        return employeeService.updateEmployee(employeeDTO, id);
    }


}

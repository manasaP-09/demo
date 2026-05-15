package org.avinash.employeemanagementsystem.service;

import jakarta.validation.Valid;
import org.avinash.employeemanagementsystem.dto.EmployeeDTO;
import org.avinash.employeemanagementsystem.exception.EmployeeAlreadyExists;
import org.avinash.employeemanagementsystem.exception.EmployeeNotFound;
import org.avinash.employeemanagementsystem.model.Employee;
import org.avinash.employeemanagementsystem.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private EmployeeRepository employeeRepository;
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee findById(String id) {
        Employee employee = employeeRepository.findById(id).orElse(null);
        if (employee == null) {
            throw new EmployeeNotFound("Employee not found with id " +id);
        }
        return employee;
    }

    public String createEmployee(Employee employee) {
        Employee emp = employeeRepository.findByName(employee.getName()).orElse(null);
        if (emp != null) {
            throw new EmployeeAlreadyExists("Employee with name "+employee.getName() +" already present in the DB !!!");
        }
        employeeRepository.save(employee);
        return "Employee created successfully";
    }

    public String updateEmployee(EmployeeDTO employeeDTO, String id) {
        Employee emp = employeeRepository.findById(id).orElse(null);
        if (emp == null) {
            throw new EmployeeNotFound("Employee not found with id " +id);
        }
        if (employeeDTO.getName() == null && employeeDTO.getEmail() == null) {
            throw new RuntimeException("Employee name and email are both null !!!");
        }
        if (employeeDTO.getName() != null ){
            Employee emp1 = employeeRepository.findByName(employeeDTO.getName()).orElse(null);
            if (emp1 != null) {
                throw new EmployeeAlreadyExists("Employee with name "+employeeDTO.getName() +" already present in the DB !!!");
            }
            emp.setName(employeeDTO.getName());
        }
        if (employeeDTO.getEmail() != null ){
            emp.setEmail(employeeDTO.getEmail());
        }
        employeeRepository.save(emp);
        return "Employee updated successfully";
    }
}

package org.avinash.employeemanagementsystem.repository;

import org.avinash.employeemanagementsystem.model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepository extends MongoRepository<Employee, String> {

    Optional<Employee> findByName(String name);

}

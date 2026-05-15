package org.avinash.employeemanagementsystem.exception;

public class EmployeeNotFound extends RuntimeException {

    public EmployeeNotFound(String exceptionMessage) {
        super(exceptionMessage);
    }
}

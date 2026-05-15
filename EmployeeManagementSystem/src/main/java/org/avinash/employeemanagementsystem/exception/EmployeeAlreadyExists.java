package org.avinash.employeemanagementsystem.exception;

public class EmployeeAlreadyExists extends RuntimeException {
    public EmployeeAlreadyExists(String s) {
        super(s);
    }
}

package org.avinash.employeemanagementsystem.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class EmployeeDTO {

    @Size(min = 1,message = "size should be atleast 2")
    private String name;
    @Size(min = 1,message = "size should be atleast 2")
    private String email;

}

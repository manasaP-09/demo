package org.avinash.employeemanagementsystem.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "emp details")
public class Employee {

    @Id
    private String id;
    @NotBlank(message = "name required !!!")
    private String name;
    @NotBlank(message = "email required !!!")
    private String email;

}

package com.brainwired.employeeapi.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotBlank(message = "name is required")
    private String name;

    @Column(nullable = false, unique = true)
    @NotBlank(message = "email is required")
    @Email(message = "Invalid email format")
    private String email;

    @Column(nullable = true)
    private String department;

    @Min(value = 0, message = "salary should be greater than 0")
    private Double salary;

    public Employee(String name, String email, String department, Double salary){
        this.name = name;
        this.email = email;
        this.department = department;
        this.salary = salary;

    }

}

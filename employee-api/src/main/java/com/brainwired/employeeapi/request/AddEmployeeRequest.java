package com.brainwired.employeeapi.request;

import lombok.Data;

@Data
public class AddEmployeeRequest {
    private Long id;
    private  String name;
    private String email;
    private String department;
    private Double salary;
}

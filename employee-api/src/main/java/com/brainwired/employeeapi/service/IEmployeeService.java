package com.brainwired.employeeapi.service;

import com.brainwired.employeeapi.entity.Employee;
import com.brainwired.employeeapi.request.AddEmployeeRequest;
import com.brainwired.employeeapi.request.EmployeeUpdateRequest;

import java.util.List;

public interface IEmployeeService {
    Employee postEmployee(AddEmployeeRequest request);

    Employee getEmployeeById(Long id);

    List<Employee> getAllEmployees();

    void deleteEmployee(Long id);

    Employee updateEmployee(Long id, EmployeeUpdateRequest request);
}

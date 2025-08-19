package com.brainwired.employeeapi.service;

import com.brainwired.employeeapi.entity.Employee;
import com.brainwired.employeeapi.exceptions.EmployeeNotFoundException;
import com.brainwired.employeeapi.repository.EmployeeRepository;
import com.brainwired.employeeapi.request.AddEmployeeRequest;
import com.brainwired.employeeapi.request.EmployeeUpdateRequest;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeService implements IEmployeeService{

    private final EmployeeRepository employeeRepository;

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
    }

    @Override
    public Employee postEmployee(AddEmployeeRequest request) {
        return employeeRepository.save(createEmployee(request));
    }

    private Employee createEmployee(AddEmployeeRequest request){
        return new Employee(
                request.getName(),
                request.getEmail(),
                request.getDepartment(),
                request.getSalary()
        );
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public void deleteEmployee(Long id) {
        if(!employeeRepository.existsById(id)){
            throw new EmployeeNotFoundException("Employee with ID " + id + " not found");
        }
        employeeRepository.deleteById(id);
    }

    @Override
    public Employee updateEmployee(Long id, EmployeeUpdateRequest request) {
       return employeeRepository.findById(id)
               .map(existingEmployee -> updateExistingEmployee(existingEmployee, request))
               .map(employeeRepository :: save)
               .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
    }

    private Employee updateExistingEmployee(Employee existingEmployee, EmployeeUpdateRequest request){
        existingEmployee.setName(request.getName());
        existingEmployee.setEmail(request.getEmail());
        existingEmployee.setDepartment(request.getDepartment());
        existingEmployee.setSalary(request.getSalary());

        return existingEmployee;
    }

}

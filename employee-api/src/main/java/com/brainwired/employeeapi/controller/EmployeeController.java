package com.brainwired.employeeapi.controller;

import com.brainwired.employeeapi.entity.Employee;
import com.brainwired.employeeapi.request.AddEmployeeRequest;
import com.brainwired.employeeapi.request.EmployeeUpdateRequest;
import com.brainwired.employeeapi.response.ApiResponse;
import com.brainwired.employeeapi.service.IEmployeeService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestController
@RequiredArgsConstructor
@RequestMapping("/employees")
@CrossOrigin("*")
public class EmployeeController {

    private final IEmployeeService employeeService;

    @PostMapping
    public ResponseEntity<ApiResponse> postEmployee(@Valid @RequestBody AddEmployeeRequest request){
        try {
            Employee theEmployee = employeeService.postEmployee(request);
            return ResponseEntity.ok(new ApiResponse("Add employee success!", theEmployee));
        } catch (Exception e) {
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(new ApiResponse(e.getMessage(), null));
        }
    }

    @GetMapping("/employee/{id}")
    public ResponseEntity<ApiResponse> getEmployeeById(@PathVariable Long id) {
        try {
            Employee employee = employeeService.getEmployeeById(id);
            return  ResponseEntity.ok(new ApiResponse("success", employee));
        } catch (Exception e) {
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(), null));
        }

    }
    @GetMapping
    public ResponseEntity<ApiResponse> getAllEmployee(){
            List<Employee> employees = employeeService.getAllEmployees();
            return  ResponseEntity.ok(new ApiResponse("success", employees));
    }

    @DeleteMapping("/employee/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Long id){
        try{
            employeeService.deleteEmployee(id);
            return new ResponseEntity<>("Employee with ID " + id + " deleted successfully", HttpStatus.OK);
        }catch (EntityNotFoundException e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @PatchMapping("/employee/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Long id, @Valid @RequestBody EmployeeUpdateRequest request){ try {
        Employee theEmployee = employeeService.updateEmployee(id, request);
        return ResponseEntity.ok(new ApiResponse("Update product success!",theEmployee ));
    } catch (Exception e) {
        return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(), null));
    }
    }


}

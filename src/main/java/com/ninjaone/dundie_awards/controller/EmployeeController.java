package com.ninjaone.dundie_awards.controller;

import com.ninjaone.dundie_awards.dto.*;
import com.ninjaone.dundie_awards.exception.EmployeeNotFoundException;
import com.ninjaone.dundie_awards.exception.OrganizationNotFoundException;
import com.ninjaone.dundie_awards.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    // get all employees
    @GetMapping()
    public List<EmployeeDto> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    // create employee rest api
    @PostMapping()
    public ResponseEntity<EmployeeDto> createEmployee(
            @Valid @RequestBody NewEmployeeRequest request,
            UriComponentsBuilder uriBuilder
    ) {
        var employeeDto = employeeService.createEmployee(request);
        var uri = uriBuilder.path("/api/v1/employees/{id}").buildAndExpand(employeeDto.getId()).toUri();

        return ResponseEntity.created(uri).body(employeeDto);
    }

    // get employee by id rest api
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable Long id) {
        var employeeDto = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(employeeDto);
    }

    // update employee rest api
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDto> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody UpdateEmployeeRequest request)
    {
        var employeeDto = employeeService.updateEmployee(id, request);
        return ResponseEntity.ok(employeeDto);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<EmployeeDto> partialUpdateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody PartialUpdateEmployeeRequest request)
    {
        var employeeDto = employeeService.partialUpdateEmployee(id, request);
        return ResponseEntity.ok(employeeDto);
    }

    // delete employee rest api
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler({OrganizationNotFoundException.class, EmployeeNotFoundException.class})
    public ResponseEntity<ErrorDto> handleNotFoundException(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorDto(ex.getMessage()));
    }
}

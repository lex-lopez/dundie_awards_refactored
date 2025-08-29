package com.ninjaone.dundie_awards.service;

import com.ninjaone.dundie_awards.dto.EmployeeDto;
import com.ninjaone.dundie_awards.dto.NewEmployeeRequest;
import com.ninjaone.dundie_awards.dto.PartialUpdateEmployeeRequest;
import com.ninjaone.dundie_awards.dto.UpdateEmployeeRequest;
import com.ninjaone.dundie_awards.exception.EmployeeNotFoundException;
import com.ninjaone.dundie_awards.exception.OrganizationNotFoundException;
import com.ninjaone.dundie_awards.mapper.EmployeeMapper;
import com.ninjaone.dundie_awards.repository.EmployeeRepository;
import com.ninjaone.dundie_awards.repository.OrganizationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final OrganizationRepository organizationRepository;
    private final EmployeeMapper employeeMapper;

    public List<EmployeeDto> getAllEmployees() {

        return employeeRepository.getAllEmployeesWithOrganization()
                .stream()
                .map(employeeMapper::toDto)
                .toList();

// used to demonstrate inefficient query due to lazy loading organization
//        var iterable = employeeRepository.findAll();
//
//        return StreamSupport.stream(iterable.spliterator(), false)
//                .map(employeeMapper::toDto)
//                .toList();
    }

    public EmployeeDto getEmployeeById(Long id) {
        var optionalEmployee = employeeRepository.findById(id);
        if (optionalEmployee.isEmpty()) {
            throw new EmployeeNotFoundException("Employee not found");
        }

        return employeeMapper.toDto(optionalEmployee.get());
    }

    public EmployeeDto createEmployee(NewEmployeeRequest request) {
        var organization = organizationRepository.findById(request.getOrganizationId()).orElseThrow(
                () -> new OrganizationNotFoundException("Organization not found")
        );

        var employee = employeeMapper.toEntity(request);
        employee.setOrganization(organization);

        return employeeMapper.toDto(employeeRepository.save(employee));
    }

    public EmployeeDto updateEmployee(Long id, UpdateEmployeeRequest request) {
        var optionalEmployee = employeeRepository.findById(id);
        if (optionalEmployee.isEmpty()) {
            throw new EmployeeNotFoundException("Employee not found");
        }

        var organization = organizationRepository.findById(request.getOrganizationId()).orElseThrow(
                () -> new OrganizationNotFoundException("Organization not found")
        );

        var employee = optionalEmployee.get();
        employee.setOrganization(organization);
        employeeMapper.updateFullEmployee(request, employee);

        return employeeMapper.toDto(employeeRepository.save(employee));
    }

    public EmployeeDto partialUpdateEmployee(Long id, PartialUpdateEmployeeRequest request) {
        var optionalEmployee = employeeRepository.findById(id);
        if (optionalEmployee.isEmpty()) {
            throw new EmployeeNotFoundException("Employee not found");
        }
        var employee = optionalEmployee.get();

        if (request.getOrganizationId() != null) {
            var organization = organizationRepository.findById(request.getOrganizationId()).orElseThrow(
                    () -> new OrganizationNotFoundException("Organization not found")
            );
            employee.setOrganization(organization);
        }

        employeeMapper.updatePartialEmployee(request, employee);

        return employeeMapper.toDto(employeeRepository.save(employee));
    }

    public void deleteEmployee(Long id) {
        var optionalEmployee = employeeRepository.findById(id);
        if (optionalEmployee.isEmpty()) {
            throw new EmployeeNotFoundException("Employee not found");
        }

        employeeRepository.delete(optionalEmployee.get());
    }
}

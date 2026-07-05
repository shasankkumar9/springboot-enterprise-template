package dev.shasank.template.service;

import dev.shasank.template.dto.CreateEmployeeRequest;
import dev.shasank.template.dto.EmployeeResponse;
import dev.shasank.template.dto.UpdateEmployeeRequest;
import dev.shasank.template.entity.Employee;
import dev.shasank.template.exception.ResourceNotFoundException;
import dev.shasank.template.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Transactional(readOnly = true)
    public List<EmployeeResponse> getAllEmployees() {
        return employeeRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public EmployeeResponse getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found for id: " + id));

        return toResponse(employee);
    }

    @Transactional
    public EmployeeResponse createEmployee(CreateEmployeeRequest request) {
        validateEmailForCreate(request.email());

        Employee employee = new Employee(request.name().trim(), request.email().trim(), request.department().trim());
        Employee savedEmployee = employeeRepository.save(employee);
        return toResponse(savedEmployee);
    }

    @Transactional
    public EmployeeResponse updateEmployee(Long id, UpdateEmployeeRequest request) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found for id: " + id));

        validateEmailForUpdate(request.email(), id);

        employee.update(request.name().trim(), request.email().trim(), request.department().trim());
        Employee savedEmployee = employeeRepository.save(employee);
        return toResponse(savedEmployee);
    }

    @Transactional
    public void deleteEmployee(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Employee not found for id: " + id);
        }

        employeeRepository.deleteById(id);
    }

    private void validateEmailForCreate(String email) {
        String normalizedEmail = email.trim();
        if (employeeRepository.existsByEmail(normalizedEmail)) {
            throw new IllegalArgumentException("Employee email already exists: " + normalizedEmail);
        }
    }

    private void validateEmailForUpdate(String email, Long id) {
        String normalizedEmail = email.trim();
        if (employeeRepository.existsByEmailAndIdNot(normalizedEmail, id)) {
            throw new IllegalArgumentException("Employee email already exists: " + normalizedEmail);
        }
    }

    private EmployeeResponse toResponse(Employee employee) {
        return new EmployeeResponse(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                employee.getDepartment());
    }
}

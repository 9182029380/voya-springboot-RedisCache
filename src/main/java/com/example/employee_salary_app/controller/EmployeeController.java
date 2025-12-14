package com.example.employee_salary_app.controller;



import com.example.employee_salary_app.dto.EmployeeDTO;
import com.example.employee_salary_app.mapper.EmployeeMapper;
import com.example.employee_salary_app.model.Employee;
import com.example.employee_salary_app.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EmployeeController {

    private final EmployeeService employeeService;
    private final EmployeeMapper employeeMapper;

    /**
     * Create a new employee
     * POST /api/employees
     */
    @PostMapping
   // @Operation(summary = "Create new employee", description = "Creates a new employee record")
    public ResponseEntity<EmployeeDTO> createEmployee(@Valid @RequestBody EmployeeDTO employeeDTO) {
        Employee employee = employeeMapper.toEntity(employeeDTO);
        Employee createdEmployee = employeeService.createEmployee(employee);
        return new ResponseEntity<>(employeeMapper.toDTO(createdEmployee), HttpStatus.CREATED);
    }

    /**
     * Get employee by ID
     * GET /api/employees/{id}
     */
    @GetMapping("/{id}")
    //@Operation(summary = "Get employee by ID", description = "Retrieves employee details by ID")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable Long id) {
        Employee employee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(employeeMapper.toDTO(employee));
    }

    /**
     * Get all employees
     * GET /api/employees
     */
    @GetMapping
   // @Operation(summary = "Get all employees", description = "Retrieves all employee records")
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employeeMapper.toDTOList(employees));
    }

    /**
     * Update employee
     * PUT /api/employees/{id}
     */
    @PutMapping("/{id}")
   // @Operation(summary = "Update employee", description = "Updates an existing employee record")
    public ResponseEntity<EmployeeDTO> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeDTO employeeDTO) {
        Employee employeeDetails = employeeMapper.toEntity(employeeDTO);
        Employee updatedEmployee = employeeService.updateEmployee(id, employeeDetails);
        return ResponseEntity.ok(employeeMapper.toDTO(updatedEmployee));
    }

    /**
     * Delete employee
     * DELETE /api/employees/{id}
     */
    @DeleteMapping("/{id}")
    //@Operation(summary = "Delete employee", description = "Deletes an employee record")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get employees by department
     * GET /api/employees/department/{department}
     */
    @GetMapping("/department/{department}")
   // @Operation(summary = "Get employees by department", description = "Retrieves employees from specific department")
    public ResponseEntity<List<EmployeeDTO>> getEmployeesByDepartment(@PathVariable String department) {
        List<Employee> employees = employeeService.getEmployeesByDepartment(department);
        return ResponseEntity.ok(employeeMapper.toDTOList(employees));
    }

    /**
     * Get employees by salary range
     * GET /api/employees/salary?min=50000&max=100000
     */
    @GetMapping("/salary")
   // @Operation(summary = "Get employees by salary range", description = "Retrieves employees within salary range")
    public ResponseEntity<List<EmployeeDTO>> getEmployeesBySalaryRange(
            @RequestParam BigDecimal min,
            @RequestParam BigDecimal max) {
        List<Employee> employees = employeeService.getEmployeesBySalaryRange(min, max);
        return ResponseEntity.ok(employeeMapper.toDTOList(employees));
    }

    /**
     * Search employees by name
     * GET /api/employees/search?name=john
     */
    @GetMapping("/search")
    //@Operation(summary = "Search employees by name", description = "Searches employees by first or last name")
    public ResponseEntity<List<EmployeeDTO>> searchEmployeesByName(@RequestParam String name) {
        List<Employee> employees = employeeService.searchEmployeesByName(name);
        return ResponseEntity.ok(employeeMapper.toDTOList(employees));
    }

    /**
     * Clear cache
     * DELETE /api/employees/cache
     */
    @DeleteMapping("/cache")
   // @Operation(summary = "Clear cache", description = "Clears all cached employee data")
    public ResponseEntity<String> clearCache() {
        employeeService.clearCache();
        return ResponseEntity.ok("Cache cleared successfully");
    }
}
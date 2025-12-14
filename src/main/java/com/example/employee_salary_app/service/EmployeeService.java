package com.example.employee_salary_app.service;

import com.example.employee_salary_app.exception.ResourceNotFoundException;
import com.example.employee_salary_app.model.Employee;
import com.example.employee_salary_app.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    /**
     * Create a new employee
     * Cache eviction to clear the entire employees cache when new employee is added
     */
    @CacheEvict(value = "employees", allEntries = true)
    public Employee createEmployee(Employee employee) {
        log.info("Creating new employee: {}", employee.getEmail());
        return employeeRepository.save(employee);
    }

    /**
     * Get employee by ID with caching
     * Cacheable annotation caches the result with key as employee ID
     */
    @Cacheable(value = "employees", key = "#id")
    @Transactional(readOnly = true)
    public Employee getEmployeeById(Long id) {
        log.info("Fetching employee from database with ID: {}", id);
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
    }

    /**
     * Get all employees with caching
     */
    @Cacheable(value = "employees", key = "'all'")
    @Transactional(readOnly = true)
    public List<Employee> getAllEmployees() {
        log.info("Fetching all employees from database");
        return employeeRepository.findAll();
    }

    /**
     * Update employee and update cache
     * CachePut updates the cache with new data
     */
    @CachePut(value = "employees", key = "#id")
    public Employee updateEmployee(Long id, Employee employeeDetails) {
        log.info("Updating employee with ID: {}", id);
        Employee employee = getEmployeeById(id);

        employee.setFirstName(employeeDetails.getFirstName());
        employee.setLastName(employeeDetails.getLastName());
        employee.setEmail(employeeDetails.getEmail());
        employee.setDepartment(employeeDetails.getDepartment());
        employee.setPosition(employeeDetails.getPosition());
        employee.setSalary(employeeDetails.getSalary());
        employee.setJoinDate(employeeDetails.getJoinDate());
        employee.setActive(employeeDetails.getActive());

        return employeeRepository.save(employee);
    }

    /**
     * Delete employee and evict from cache
     * CacheEvict removes the specific entry from cache
     */
    @CacheEvict(value = "employees", key = "#id")
    public void deleteEmployee(Long id) {
        log.info("Deleting employee with ID: {}", id);
        Employee employee = getEmployeeById(id);
        employeeRepository.delete(employee);
    }

    /**
     * Get employees by department
     */
    @Cacheable(value = "employees", key = "'department-' + #department")
    @Transactional(readOnly = true)
    public List<Employee> getEmployeesByDepartment(String department) {
        log.info("Fetching employees by department: {}", department);
        return employeeRepository.findByDepartment(department);
    }

    /**
     * Get employees by salary range
     */
    @Transactional(readOnly = true)
    public List<Employee> getEmployeesBySalaryRange(BigDecimal minSalary, BigDecimal maxSalary) {
        log.info("Fetching employees with salary between {} and {}", minSalary, maxSalary);
        return employeeRepository.findBySalaryRange(minSalary, maxSalary);
    }

    /**
     * Search employees by name
     */
    @Transactional(readOnly = true)
    public List<Employee> searchEmployeesByName(String name) {
        log.info("Searching employees with name: {}", name);
        return employeeRepository.searchByName(name);
    }

    /**
     * Clear all cache entries
     */
    @CacheEvict(value = "employees", allEntries = true)
    public void clearCache() {
        log.info("Clearing all employee cache");
    }
}

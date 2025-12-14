package com.example.employee_salary_app.config;

import com.example.employee_salary_app.model.Employee;
import com.example.employee_salary_app.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final EmployeeRepository employeeRepository;

    @Override
    public void run(String... args) {
        // Load sample data only if database is empty
        if (employeeRepository.count() == 0) {
            loadSampleData();
        }
    }

    private void loadSampleData() {
        Employee emp1 = Employee.builder()
                .firstName("John")
                .lastName("Doe")
                .email("john.doe@company.com")
                .department("Engineering")
                .position("Senior Software Engineer")
                .salary(new BigDecimal("95000.00"))
                .joinDate(LocalDate.of(2020, 3, 15))
                .active(true)
                .build();

        Employee emp2 = Employee.builder()
                .firstName("Jane")
                .lastName("Smith")
                .email("jane.smith@company.com")
                .department("Marketing")
                .position("Marketing Manager")
                .salary(new BigDecimal("85000.00"))
                .joinDate(LocalDate.of(2019, 7, 20))
                .active(true)
                .build();

        Employee emp3 = Employee.builder()
                .firstName("Mike")
                .lastName("Johnson")
                .email("mike.johnson@company.com")
                .department("Engineering")
                .position("DevOps Engineer")
                .salary(new BigDecimal("90000.00"))
                .joinDate(LocalDate.of(2021, 1, 10))
                .active(true)
                .build();

        Employee emp4 = Employee.builder()
                .firstName("Sarah")
                .lastName("Williams")
                .email("sarah.williams@company.com")
                .department("HR")
                .position("HR Manager")
                .salary(new BigDecimal("80000.00"))
                .joinDate(LocalDate.of(2018, 5, 5))
                .active(true)
                .build();

        Employee emp5 = Employee.builder()
                .firstName("David")
                .lastName("Brown")
                .email("david.brown@company.com")
                .department("Finance")
                .position("Financial Analyst")
                .salary(new BigDecimal("75000.00"))
                .joinDate(LocalDate.of(2022, 9, 1))
                .active(true)
                .build();

        employeeRepository.save(emp1);
        employeeRepository.save(emp2);
        employeeRepository.save(emp3);
        employeeRepository.save(emp4);
        employeeRepository.save(emp5);

        System.out.println("Sample employee data loaded successfully!");
    }
}


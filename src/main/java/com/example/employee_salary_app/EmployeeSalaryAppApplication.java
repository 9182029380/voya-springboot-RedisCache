package com.example.employee_salary_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class EmployeeSalaryAppApplication {

	public static void main(String[] args) {

		SpringApplication.run(EmployeeSalaryAppApplication.class, args);
		System.out.println("\n===========================================");
		System.out.println("Employee Salary Application Started!");
		System.out.println("===========================================");
		System.out.println("API Base URL: http://localhost:9901/api/employees");
		System.out.println("H2 Console: http://localhost:9901/h2-console");
		System.out.println("===========================================\n");

	}

}

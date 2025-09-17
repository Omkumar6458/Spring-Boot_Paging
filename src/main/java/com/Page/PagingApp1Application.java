package com.Page;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.Page.entity.Employee;
import com.Page.repository.EmployeeRepository;

@SpringBootApplication
public class PagingApp1Application {

	public static void main(String[] args) {
		SpringApplication.run(PagingApp1Application.class, args);
	}

	
	

    @Bean
    CommandLineRunner init(EmployeeRepository repo) {
        return args -> {
            repo.save(new Employee("Amit", "IT"));
            repo.save(new Employee("Sita", "HR"));
            repo.save(new Employee("Ravi", "Finance"));
            repo.save(new Employee("Priya", "Marketing"));
            repo.save(new Employee("Karan", "IT"));
            repo.save(new Employee("Nisha", "Sales"));
            repo.save(new Employee("Vikram", "Support"));
            repo.save(new Employee("Anita", "IT"));
            repo.save(new Employee("Rohit", "Finance"));
            repo.save(new Employee("Maya", "HR"));
        };
	
}
}
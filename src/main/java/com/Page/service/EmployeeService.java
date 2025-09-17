package com.Page.service;
import org.springframework.data.domain.Page;  // ✅ Correct


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.Page.entity.Employee;
import com.Page.repository.EmployeeRepository;

@Service
public class EmployeeService {
  
@Autowired
 private EmployeeRepository repo;
    
    public Page<Employee> getPaginatedEmployees(int page, int size)
    {
    	
    	return repo.findAll(PageRequest.of(page, size));
    	
    }

}

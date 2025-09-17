package com.Page.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;   // ✅ Correct Page
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.Page.entity.Employee;       // ✅ Your entity
import com.Page.service.EmployeeService;

@Controller
public class EmployeeControlller {

    @Autowired
    private EmployeeService service;

    @GetMapping("/employees")
    public String viewEmployees(@RequestParam(defaultValue = "0") int page,
                                Model model) {
        int pageSize = 5;
        Page<Employee> empPage = service.getPaginatedEmployees(page, pageSize);

        model.addAttribute("empPage", empPage);
        model.addAttribute("currentPage", page);

        return "employees"; // matches employees.html
    }
}

package com.example.Lad4.controller;

import com.example.Lad4.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class EmployeeController {

    @GetMapping("/employees")
    public String listEmployees(Model model) {
        List<Employee> employees = List.of(
                new Employee(1, "Nguyễn Văn A", 800),
                new Employee(2, "Trần Thị B", 1200),
                new Employee(3, "Lê Văn C", 1500),
                new Employee(4, "Phạm Thị D", 950),
                new Employee(5, "Hoàng Văn E", 2000)
        );
        model.addAttribute("employees", employees);
        return "list-employees"; // sẽ resolve đến /WEB-INF/views/list-employees.jsp
    }
}

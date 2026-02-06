package com.example.demo.controller;

import com.example.demo.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class EmployeeController {

    @GetMapping("/employee")
    public String showEmployee(Model model) {

        // 1️⃣ Dữ liệu cứng - 1 nhân viên
        Employee emp = new Employee(1, "Nguyen Van A", 1500);

        // Đẩy sang View
        model.addAttribute("employee", emp);

        // 2️⃣ Thử thách: Danh sách 5 nhân viên
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "A", 1000));
        employees.add(new Employee(2, "B", 1200));
        employees.add(new Employee(3, "C", 1400));
        employees.add(new Employee(4, "D", 1600));
        employees.add(new Employee(5, "E", 1800));

        model.addAttribute("employees", employees);

        return "employee"; // employee.html
    }
}

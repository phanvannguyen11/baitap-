package com.example.Lab5.controller;



import com.example.Lab5.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.LinkedHashMap;
import java.util.Map;

@Controller
public class EmployeeController {

    // 👉 MỞ FORM
    @GetMapping("/add")
    public String showForm(Model model) {

        model.addAttribute("employee", new Employee());

        Map<String, String> departments = new LinkedHashMap<>();
        departments.put("CNTT", "CNTT");
        departments.put("Nhân sự", "Nhân sự");
        departments.put("Kinh doanh", "Kinh doanh");

        model.addAttribute("departments", departments);

        return "add-employee";
    }

    // 👉 XỬ LÝ NÚT GỬI (CÁI BẠN ĐANG THIẾU ❌)
    @PostMapping("/add")
    public String submitForm(
            @ModelAttribute("employee") Employee employee,
            Model model) {

        model.addAttribute("employee", employee);
        return "result";
    }
}

package com.example.project.baitap6;

import com.example.project.baitap3.model.Employee;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/baitap6")
public class ThymeleafController {

    // Sử dụng ArrayList để có thể .add() nhân viên mới
    // Chú ý: Dùng Constructor (id, name, salary, email) bạn vừa thêm vào Model
    private static List<Employee> employeeList = new ArrayList<>(Arrays.asList(
            new Employee(1, "Lê Tấn Quốc Đạt", 1600.0, "dat@gmail.com"),
            new Employee(2, "Nguyễn Văn A", 900.0, "a@gmail.com"),
            new Employee(3, "Trần Thị B", 1200.0, "b@gmail.com")
    ));

    @GetMapping("/list")
    public String listEmployees(Model model) {
        model.addAttribute("employees", employeeList);
        return "list-employees";
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("employee", new Employee());
        prepareDepartments(model);
        return "add-employee";
    }

    @PostMapping("/save")
    public String saveEmployee(@Valid @ModelAttribute("employee") Employee employee,
                               BindingResult result,
                               Model model) {
        if (result.hasErrors()) {
            prepareDepartments(model);
            return "add-employee";
        }

        // Logic tự tăng ID và thêm vào danh sách chung
        int newId = employeeList.isEmpty() ? 1 : employeeList.get(employeeList.size() - 1).getId() + 1;
        employee.setId(newId);

        employeeList.add(employee);

        // Chuyển hướng về trang danh sách để thấy người mới
        return "redirect:/baitap6/list";
    }

    private void prepareDepartments(Model model) {
        Map<String, String> departments = new HashMap<>();
        departments.put("CNTT", "Công nghệ thông tin");
        departments.put("NS", "Nhân sự");
        departments.put("KD", "Kinh doanh");
        model.addAttribute("deptMap", departments);
    }
}
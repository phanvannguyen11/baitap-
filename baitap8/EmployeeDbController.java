package com.example.project.baitap8;

import com.example.project.baitap3.model.Employee;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/baitap8")
public class EmployeeDbController {

    @Autowired
    private EmployeeService service; // Gọi sang tầng Service xử lý DB

    // 1. Hiển thị danh sách từ Database
    @GetMapping("/list")
    public String listEmployees(Model model) {
        model.addAttribute("employees", service.getAll());
        return "list-employees";
    }

    // 2. Hiển thị form thêm mới
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new Employee());
        prepareData(model);
        return "add-employee";
    }

    // 3. CHỖ BẠN HỎI: Hiển thị form Sửa (Edit)
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        Employee employee = service.getById(id);
        model.addAttribute("employee", employee);
        prepareData(model); // Nạp lại danh sách phòng ban
        return "add-employee";
    }

    // 4. Xử lý Lưu (dùng chung cho cả Thêm và Sửa)
    @PostMapping("/save")
    public String saveEmployee(@Valid @ModelAttribute("employee") Employee employee,
                               BindingResult result, Model model) {
        if (result.hasErrors()) {
            prepareData(model);
            return "add-employee";
        }
        service.save(employee); // Lưu xuống MySQL
        return "redirect:/baitap8/list";
    }

    // 5. Xử lý Xóa
    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable int id) {
        service.delete(id);
        return "redirect:/baitap8/list";
    }

    // Hàm phụ trợ nạp dữ liệu cho Select box
    private void prepareData(Model model) {
        Map<String, String> departments = new HashMap<>();
        departments.put("CNTT", "Công nghệ thông tin");
        departments.put("NS", "Nhân sự");
        departments.put("KD", "Kinh doanh");
        model.addAttribute("deptMap", departments);
    }
}
package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalculatorController {

    // Hiển thị form
    @GetMapping("/calculator")
    public String showForm() {
        return "calculator";
    }

    // Xử lý form POST
    @PostMapping("/calculate")
    public String calculate(
            @RequestParam("a") double a,
            @RequestParam("b") double b,
            @RequestParam("operator") String operator,
            Model model) {

        double result = 0;

        switch (operator) {
            case "+":
                result = a + b;
                break;
            case "-":
                result = a - b;
                break;
            case "*":
                result = a * b;
                break;
            case "/":
                if (b != 0) {
                    result = a / b;
                } else {
                    model.addAttribute("error", "Không thể chia cho 0");
                    return "calculator";
                }
                break;
        }

        model.addAttribute("result", result);
        model.addAttribute("a", a);
        model.addAttribute("b", b);

        return "calculator";
    }
}

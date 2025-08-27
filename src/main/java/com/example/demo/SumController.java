package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class SumController {

    @GetMapping("/")
    public String index() {
        return "index"; // -> sucht nach src/main/resources/templates/index.html
    }

    @PostMapping("/sum")
    public String sum(@RequestParam int a, @RequestParam int b, Model model) {
        int result = a + b;
        model.addAttribute("result", result);
        return "index";
    }
}

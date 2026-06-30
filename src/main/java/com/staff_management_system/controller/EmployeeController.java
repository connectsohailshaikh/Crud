package com.staff_management_system.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/web/emp")
public class EmployeeController {

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "adminDashboard";
    }

    @GetMapping("/addEmployee")
    public String addEmployeePage() {
        return "addEmployeeForm";
    }

    @GetMapping("/updateEmployee")
    public String updateEmployeePage() {
        return "updateEmployee";
    }

}
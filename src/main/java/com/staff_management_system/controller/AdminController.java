package com.staff_management_system.controller;

import com.staff_management_system.entity.Employee;
import com.staff_management_system.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private EmployeeService employeeService;

    public AdminController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }

    @GetMapping("/employees")
    public List<Employee> employeeList(){
        List<Employee> employees = employeeService.getAllEmployee();
        return  employees;
    }

    @GetMapping("/employees/{id}")
    public Employee getEmployeeById(@PathVariable Long id){
        Employee employee = employeeService.findById(id);
        return employee;
    }

    @PostMapping("/employee")
    public void saveEmployee(@RequestBody Employee employee){
        employeeService.saveEmployee(employee);
    }

    @DeleteMapping("/employees")
    public void deleteEmployee(@PathVariable Long id){
        employeeService.deleteByEmp(id);
    }

}

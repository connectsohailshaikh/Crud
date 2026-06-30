package com.staff_management_system.controller;

import com.staff_management_system.entity.Employee;
import com.staff_management_system.entity.User;
import com.staff_management_system.repository.UserRepository;
import com.staff_management_system.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/emp")
public class EmployeeRestController {

    private final EmployeeService employeeService;
    private final UserRepository userRepository;

    @Autowired
    public EmployeeRestController(EmployeeService employeeService,
                                  UserRepository userRepository) {
        this.employeeService = employeeService;
        this.userRepository = userRepository;
    }

    //Who is loggedIn User right now.
    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(Authentication authentication){

       String username =  authentication.getName();

       User user = userRepository.findByUsername(username).orElseThrow();

       HashMap<String, Object> response = new HashMap<>();
       response.put("role", user.getRole());
       response.put("employeeId", user.getEmployee()!=null ? user.getEmployee().getId() : null);

       return ResponseEntity.ok(response);
    }

   @GetMapping("/getEmployee")
   public ResponseEntity<List<Employee>> getAllEmployee(){
        return ResponseEntity.ok(employeeService.getAllEmployee());
   }

   @GetMapping("/getEmployee/{id}")
   public ResponseEntity<Employee> getEmployee(@PathVariable Long id){
        return ResponseEntity.ok(employeeService.findById(id));
   }

   @PostMapping("/save")
   public ResponseEntity<String> saveEmployee(@RequestBody Employee employee){
        boolean existAlready = employeeService.saveEmployee(employee);
        if(existAlready) {
            return ResponseEntity.badRequest().body("Email already exist!!!");
        }
        return ResponseEntity.ok("Employee Saved");
   }

   @PutMapping("/update/{id}")
   public ResponseEntity<String> updateEmployee(@RequestBody Employee employee){
        employeeService.saveEmployee(employee);
        return ResponseEntity.ok("Employee Updated");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Long id){
        employeeService.deleteByEmp(id);
        return ResponseEntity.ok("Employee Deleted");
    }

}
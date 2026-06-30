package com.staff_management_system.service;

import com.staff_management_system.entity.Employee;
import com.staff_management_system.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private EmployeeRepo employeeRepo;

    @Autowired
    public EmployeeService(EmployeeRepo employeeRepo){
        this.employeeRepo = employeeRepo;
    }

    public List<Employee> getAllEmployee(){
       List empList = employeeRepo.findAllByOrderByLastNameAsc();
       return empList;
    }

    public Employee findById(Long id){
       Optional<Employee> employee =  employeeRepo.findById(id);

       Employee emp = null;

       if(employee.isPresent()){
           emp = employee.get();
       }else{
           throw new NullPointerException("Employee Id is Null: " + employee);
       }

       return emp;

    }

    public boolean saveEmployee(Employee employee){

        String email = employee.getEmail();

        boolean exist = employeeRepo.existsByEmail(employee.getEmail());

        boolean result = true;

        if(exist){
            return result;
        }else{
            employeeRepo.save(employee);
            result = false;
            return result;
        }


    }

    public void deleteByEmp(Long id){
        employeeRepo.deleteById(id);
    }





}

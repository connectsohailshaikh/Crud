package com.staff_management_system.repository;

import com.staff_management_system.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Long> {

    List<Employee> findAllByOrderByLastNameAsc();

    boolean existsByEmail(String email);

}

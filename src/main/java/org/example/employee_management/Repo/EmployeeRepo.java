package org.example.employee_management.Repo;

import org.example.employee_management.Dto.EmployeeDto;
import org.example.employee_management.Models.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface EmployeeRepo extends JpaRepository<Employee, Integer> {
    public
    @Query(value = "select * from employee_table where phone_number = ?1", nativeQuery = true)
    Optional<Employee> findByPhoneNumber(String phoneNumber);
}



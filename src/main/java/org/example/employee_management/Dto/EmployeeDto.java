package org.example.employee_management.Dto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.employee_management.Models.Address;
//import org.example.employee_management.Models.Address;
//import org.example.employee_management.Models.Department;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDto {
    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private String phoneNumber;

    private Double salary;

    private String hireDate;

    private DepartmentDto department;

    private Long dept_id;

    private AddressDto address;
}

package org.example.employee_management.Models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "EmployeeTable" , uniqueConstraints = {
        @UniqueConstraint(columnNames = "phone_number" , name = "uk_emp_mobile")
})
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "emp_id")
    private Long id;
    @Column(name = "first_name" , length = 100 ,nullable = false )
    private String firstName;
    @Column(name = "last_name" , length = 100 ,nullable = false )
    private String lastName;
    @Column(name = "email" , length = 100 ,nullable = false )
    private String email;
    @Column(name = "phone_number" , length = 10 ,nullable = false )
    private String phoneNumber;
    @Column(name = "salary" , length = 100 ,nullable = false )
    private Double salary;
    @Column(name = "hire_date" , length = 100 ,nullable = false )
    private String hireDate;

    @ManyToOne(fetch = FetchType.EAGER )
    @JoinColumn(name = "department_dept_id"  ,nullable = false, foreignKey = @ForeignKey(name = "fk_dept_id"))
    private Department department;
//
    @OneToOne(fetch = FetchType.LAZY  , cascade = CascadeType.ALL )
    @JoinColumn(name = "address_add_id" , nullable = false , foreignKey = @ForeignKey(name = "fk_add_id"))
    private Address address;

}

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
@Table(name = "DepartmentTable")
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "dept_id")
    private Long dept_id;
    @Column(name = "dept_name", nullable = false, length = 100)
    private String deptName;
    @Column(name = "dept_location", nullable = false, length = 100)
    private String location;

    public Department(Long dept_id) {
        this.dept_id = dept_id;
    }
}

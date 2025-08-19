package org.example.employee_management.Repo;

import org.example.employee_management.Dto.DepartmentDto;
import org.example.employee_management.Models.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface DeptRepo extends JpaRepository<Department, Long> {
    @Query(value = "select * from department_table where dept_id=?1", nativeQuery = true)
    Optional<Department> findByDeptId(Long deptId);
}

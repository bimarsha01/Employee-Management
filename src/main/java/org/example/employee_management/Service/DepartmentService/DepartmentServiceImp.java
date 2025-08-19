package org.example.employee_management.Service.DepartmentService;

import org.example.employee_management.Converter.DepartmentConverter;
import org.example.employee_management.Dto.DepartmentDto;
import org.example.employee_management.Models.Department;
import org.example.employee_management.Models.Employee;
import org.example.employee_management.Repo.DeptRepo;
import org.example.employee_management.Repo.EmployeeRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentServiceImp implements DepartmentService{
    public DeptRepo deptRepo;
    public EmployeeRepo employeeRepo;
    public DepartmentConverter departmentConverter;

    public DepartmentServiceImp(DeptRepo deptRepo, DepartmentConverter departmentConverter , EmployeeRepo employeeRepo) {

        this.deptRepo = deptRepo;
        this.departmentConverter = departmentConverter;
        this.employeeRepo = employeeRepo;
    }

    @Override
    public DepartmentDto save(DepartmentDto departmentDto) {
        Department department = departmentConverter.toEntity(departmentDto);
        department = deptRepo.save(department);
        departmentDto = departmentConverter.toDto(department);
        return departmentDto;
    }

    @Override
    public DepartmentDto update(DepartmentDto departmentDto) {
        return null;
    }

    @Override
    public List<DepartmentDto> findAll() {
        List<Department> departments = deptRepo.findAll();
         return departmentConverter.toDtoList(departments);
    }

    @Override
    public DepartmentDto saveById(DepartmentDto departmentDto) {
        return null;
    }

    @Override
    public DepartmentDto findByDeptId(Long dept_id) {
        Optional<Department> optionalDepartment = deptRepo.findByDeptId(dept_id);
        if (optionalDepartment.isPresent()) {
            return departmentConverter.toDto(optionalDepartment.get());
        } else {
            return null;
        }
    }
    }

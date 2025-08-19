package org.example.employee_management.Converter;

import org.example.employee_management.Dto.DepartmentDto;
import org.example.employee_management.Models.Department;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DepartmentConverter extends AbstractConverter<DepartmentDto , Department> {
    @Override
    public DepartmentDto toDto(Department department) {
        DepartmentDto departmentDto = new DepartmentDto();
        departmentDto.setDeptName(department.getDeptName());
        departmentDto.setLocation(department.getLocation());
        return departmentDto;
    }

    @Override
    public List<DepartmentDto> toDtoList(List<Department> entity) {
       List<DepartmentDto> departmentDtos = new ArrayList<>();
       for(Department department : entity){
           departmentDtos.add(toDto(department));

       }
       return departmentDtos;
    }

    @Override
    public Department toEntity(DepartmentDto departmentDto) {
      Department department = new Department();
      department.setDept_id(departmentDto.getDept_id());
      department.setDeptName(departmentDto.getDeptName());
      department.setLocation(departmentDto.getLocation());
      return department;
    }
}

package org.example.employee_management.Service.DepartmentService;

import org.example.employee_management.Dto.DepartmentDto;
import org.example.employee_management.Service.CRUDservice;

public interface DepartmentService extends CRUDservice<DepartmentDto , Integer> {


    DepartmentDto findByDeptId(Long dept_id);
}

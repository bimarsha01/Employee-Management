package org.example.employee_management.Service.EmployeeService;

import org.example.employee_management.Dto.EmployeeDto;
import org.example.employee_management.Service.CRUDservice;

public interface EmployeeService  extends CRUDservice<EmployeeDto , Integer> {
    EmployeeDto findEmployeeByPhoneNumber(String phoneNumber);
}

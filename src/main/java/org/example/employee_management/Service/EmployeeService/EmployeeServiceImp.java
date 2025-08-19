package org.example.employee_management.Service.EmployeeService;

import org.example.employee_management.Converter.EmployeeConverter;
import org.example.employee_management.Dto.EmployeeDto;
import org.example.employee_management.Models.Employee;
import org.example.employee_management.Repo.DeptRepo;
import org.example.employee_management.Repo.EmployeeRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImp implements EmployeeService {

    private final EmployeeRepo employeeRepo;
    private final DeptRepo deptRepo;
    private final EmployeeConverter employeeConverter;

    public EmployeeServiceImp(EmployeeRepo employeeRepo, DeptRepo deptRepo, EmployeeConverter employeeConverter) {
        this.employeeRepo = employeeRepo;
        this.deptRepo = deptRepo;
        this.employeeConverter = employeeConverter;
    }

    @Override
    public EmployeeDto save(EmployeeDto employeeDto) {
        Employee employee = employeeConverter.toEntity(employeeDto);
        Long deptId = employeeDto.getDept_id();
        employee.setDepartment(
                deptRepo.findById(deptId)
                        .orElseThrow(() -> new RuntimeException("Department not found"))
        );

        // save employee
        employee = employeeRepo.save(employee);

        // convert back to DTO and return
        return employeeConverter.toDto(employee);
    }

    @Override
    public EmployeeDto update(EmployeeDto employeeDto) {
        return null;
    }

    @Override
    public List<EmployeeDto> findAll() {
        List<Employee> employees = employeeRepo.findAll();
        return employeeConverter.toDtoList(employees);
    }

    @Override
    public EmployeeDto saveById(EmployeeDto employeeDto) {
        return null;
    }

    @Override
    public EmployeeDto findEmployeeByPhoneNumber(String phoneNumber) {
        Optional<Employee> optionalCustomer = employeeRepo.findByPhoneNumber(phoneNumber);
        if (optionalCustomer.isPresent()) {
            return employeeConverter.toDto(optionalCustomer.get());
        } else {
                return null;
        }
    }
}

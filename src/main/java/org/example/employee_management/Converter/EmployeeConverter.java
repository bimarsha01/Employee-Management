package org.example.employee_management.Converter;

import org.example.employee_management.Dto.AddressDto;
import org.example.employee_management.Dto.DepartmentDto;
import org.example.employee_management.Dto.EmployeeDto;
import org.example.employee_management.Models.Address;
import org.example.employee_management.Models.Department;
import org.example.employee_management.Models.Employee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeConverter extends AbstractConverter<EmployeeDto, Employee> {

    @Override
    public EmployeeDto toDto(Employee employee) {
        EmployeeDto employeeDto = new EmployeeDto();
        employeeDto.setId(employee.getId());
        employeeDto.setFirstName(employee.getFirstName());
        employeeDto.setLastName(employee.getLastName());
        employeeDto.setEmail(employee.getEmail());
        employeeDto.setPhoneNumber(employee.getPhoneNumber());
        employeeDto.setSalary(employee.getSalary());
        employeeDto.setHireDate(employee.getHireDate());

        if (employee.getAddress() != null) {
            AddressDto addressDto = new AddressDto();
            addressDto.setAdd_id(employee.getAddress().getAdd_id());
            addressDto.setStreet(employee.getAddress().getStreet());
            addressDto.setCity(employee.getAddress().getCity());
            addressDto.setState(employee.getAddress().getState());
            addressDto.setPostal(employee.getAddress().getPostal());

            employeeDto.setAddress(addressDto);
        }
        if (employee.getDepartment() != null) {
            DepartmentDto departmentDto = new DepartmentDto();
            departmentDto.setDept_id(employee.getDepartment().getDept_id());
            departmentDto.setDeptName(employee.getDepartment().getDeptName());
            departmentDto.setLocation(employee.getDepartment().getLocation());
            employeeDto.setDepartment(departmentDto);
        }
        return employeeDto;
    }

    @Override
    public List<EmployeeDto> toDtoList(List<Employee> entity) {
        List<EmployeeDto> employeeDtos = new ArrayList<>();
        for (Employee employee : entity) {
            employeeDtos.add(toDto(employee));
        }
        return employeeDtos;
    }

    @Override
    public Employee toEntity(EmployeeDto employeeDto) {
        Employee employee = new Employee();
        employee.setFirstName(employeeDto.getFirstName());
        employee.setLastName(employeeDto.getLastName());
        employee.setEmail(employeeDto.getEmail());
        employee.setPhoneNumber(employeeDto.getPhoneNumber());
        employee.setSalary(employeeDto.getSalary());
        employee.setHireDate(employeeDto.getHireDate());

        if (employeeDto.getAddress() != null) {
            Address address = new Address();
            address.setStreet(employeeDto.getAddress().getStreet());
            address.setCity(employeeDto.getAddress().getCity());
            address.setState(employeeDto.getAddress().getState());
            address.setPostal(employeeDto.getAddress().getPostal());
            employee.setAddress(address);
        }
        if (employeeDto.getDept_id() != null) {
            employee.setDepartment(new Department(employeeDto.getDept_id()));
        }

        return employee;
    }
}

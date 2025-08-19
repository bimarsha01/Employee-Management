package org.example.employee_management.Contoller;

import org.example.employee_management.Dto.DepartmentDto;
import org.example.employee_management.Models.Department;
import org.example.employee_management.Repo.DeptRepo;
import org.example.employee_management.Response.ApiResponse;
import org.example.employee_management.Service.DepartmentService.DepartmentService;
import org.example.employee_management.Service.EmployeeService.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department")
public class DeptController extends BaseController{

    public final DepartmentService departmentService;
    public final DeptRepo deptRepo;

    public DeptController(DepartmentService departmentService, DeptRepo deptRepo) {
        this.departmentService = departmentService;
        this.deptRepo = deptRepo;
    }
@PostMapping("/save")
    public ResponseEntity<ApiResponse> saveDept(@RequestBody DepartmentDto departmentDto){
    departmentDto = departmentService.save(departmentDto);
if(departmentDto != null){
        return ResponseEntity.ok(successResponse("Department Created Successfully " , Boolean.TRUE , departmentDto));
}
else{
    return ResponseEntity.ok(successResponse("Department Created Successfully " , Boolean.FALSE , departmentDto));
}
}
@GetMapping("/departments")
    public ResponseEntity<ApiResponse> getAllDepartment(){
    List<DepartmentDto> departments = departmentService.findAll();
    if(!departments.isEmpty()){
        return ResponseEntity.ok(successResponse("customer list fetched successfully", Boolean.TRUE, departments));
    } else {
        return ResponseEntity.ok(successResponse("Customer fetch failed", Boolean.FALSE, departments));

    }
}

@GetMapping
    public ResponseEntity<ApiResponse> getDeptyId(@RequestParam ("dept_id") Long dept_id){
        DepartmentDto departmentDto = departmentService.findByDeptId();
}

}

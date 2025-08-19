package org.example.employee_management.Contoller;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.employee_management.Dto.EmployeeDto;
import org.example.employee_management.Response.ApiResponse;
import org.example.employee_management.Service.EmployeeService.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController extends BaseController {

    public final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/save")
    public ResponseEntity<ApiResponse> saveCustomer(@RequestBody EmployeeDto employeeDto){
       employeeDto = employeeService.save(employeeDto);
       if(employeeDto != null){
           return ResponseEntity.ok(successResponse("Employee Created Successfully" , Boolean.TRUE , employeeDto));
       }
       else{
           return ResponseEntity.ok(successResponse("Employee Created Successfully" , Boolean.FALSE , employeeDto));
       }
   }
   @GetMapping("/get-all-employee")
    public ResponseEntity<ApiResponse> getAllEmployee(){
        List<EmployeeDto> employeeDtoList = employeeService.findAll();
        if(!employeeDtoList.isEmpty()){
            return ResponseEntity.ok(successResponse("customer list fetched successfully", Boolean.TRUE, employeeDtoList));
        } else {
            return ResponseEntity.ok(successResponse("Customer fetch failed", Boolean.FALSE, employeeDtoList));

        }
   }
   @GetMapping("/find-by-mobile-number/")
       public ResponseEntity<ApiResponse> findByMobileNumber(@RequestParam ("phoneNumber") String PhoneNumber){
        EmployeeDto employeeDto = employeeService.findEmployeeByPhoneNumber(PhoneNumber);
       if(employeeDto != null){
           return ResponseEntity.ok(successResponse("customer list fetched successfully", Boolean.TRUE, employeeDto));
       } else {
           return ResponseEntity.ok(successResponse("Customer fetch failed", Boolean.FALSE, employeeDto));

       }
       }
}

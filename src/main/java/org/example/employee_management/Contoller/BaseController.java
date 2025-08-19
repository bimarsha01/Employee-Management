package org.example.employee_management.Contoller;

import org.example.employee_management.Response.ApiResponse;

public class BaseController {
    public ApiResponse successResponse(String message , Boolean status , Object data){
        return new ApiResponse(message , status , data);

    }public ApiResponse failureResponse(String message , Boolean status , Object data){
        return new ApiResponse(message , status , data);
    }
}

package org.example.employee_management.ControllerAdvice;


import org.example.employee_management.Response.ApiResponse;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse> handleValidationError(DataIntegrityViolationException ex){
        ConstraintViolationException cve = (ConstraintViolationException) ex.getCause();
        String message = cve.getConstraintName();
        String[] constraintArray = message.split("\\.");
        String constraintName = constraintArray[1];
        String messages = constraintName + MessageConstant.Mobile_Number_Already_Exist;
        ApiResponse error = new ApiResponse(messages, false , ex.getMostSpecificCause().getMessage());
        return new ResponseEntity<>(error , HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse> handleGlobalException(Exception e){
        ApiResponse error = new ApiResponse("Internal server error" , false , e.getMessage());
        return new ResponseEntity<>(error , HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

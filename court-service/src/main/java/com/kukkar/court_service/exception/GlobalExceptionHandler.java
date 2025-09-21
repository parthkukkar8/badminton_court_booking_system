package com.kukkar.court_service.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    //Handle validation errors (that will come in request dto if constraints of request dto violate )
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleValidationErrors(MethodArgumentNotValidException ex){

        Map<String,String>errors=new HashMap<>();

        ex.getBindingResult().getAllErrors().forEach(error ->{
            String fieldName = ((FieldError)error).getField();
            String message = error.getDefaultMessage();
            errors.put(fieldName,message);
        });



        return new ResponseEntity<>(errors,HttpStatus.BAD_REQUEST);

        
    }

    //Handle duplicate court case 
    @ExceptionHandler(CourtAlreadyExistException.class)
    public ResponseEntity<String>handleCourtAlreadyExistsException(CourtAlreadyExistException ex){

        return new ResponseEntity<>(ex.getMessage(),HttpStatus.CONFLICT);

    }

    //Handle DB persistence issues
    @ExceptionHandler(CourtPersistenceException.class)
    public ResponseEntity<String>handlePersistenceError(CourtPersistenceException ex){

        return new ResponseEntity<>(ex.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);

        
    }


    //Fallback for all other exceptions
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String>handleGenral(Exception ex){
        return new ResponseEntity<>(ex.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
    }
    
}

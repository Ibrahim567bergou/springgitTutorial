package com.employee.crud.exceptions.handler;


import com.employee.crud.exceptions.ErrorResponse;
import com.employee.crud.exceptions.ObjectNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@AllArgsConstructor
public class ExceptionControllerAdvice {

    @ExceptionHandler(ObjectNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ObjectNotFoundException ex){
        ErrorResponse er = new ErrorResponse(
                "Not found",
                ex.getMessage()
        );
        return new ResponseEntity<>(er, HttpStatus.NOT_FOUND);
    }
}

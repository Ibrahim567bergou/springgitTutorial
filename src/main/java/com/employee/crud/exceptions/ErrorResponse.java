package com.employee.crud.exceptions;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
public class ErrorResponse {

    private String status;
    private  Object message;

    public ErrorResponse() {
        // constructeur vide
    }

    public ErrorResponse(String status, Object message) {
        this.status = status;
        this.message = message;
    }

    // getters
    public String getStatus() { return status; }
    public Object getMessage() { return message; }

}

package com.employee.crud.exceptions;

public class ObjectNotFoundException extends RuntimeException {

    public ObjectNotFoundException(String entity, Integer id){
        super(entity + "with id : "+ id + " not found");
    }
}

package com.employee.crud.constant;

import org.springframework.http.ResponseEntity;

import java.util.Map;

import static com.employee.crud.constant.RequestNameConstant.REQUEST_DATE;
import static com.employee.crud.constant.RequestNameConstant.REQUEST_STATUS;
import static com.employee.crud.constant.StatusCodeConstant.STATUS_OK;

public class RESPONSE {

    public static ResponseEntity<Object> RESPONSE_DATA(Object data){
        return ResponseEntity.ok(
                Map.of(
                      REQUEST_STATUS , STATUS_OK ,
                      REQUEST_DATE , data
                )
        );
    }
}

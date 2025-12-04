package com.VehiclesServiceManagment.ExceptionLayer;

import com.VehiclesServiceManagment.DtoLayer.ResponseStructure;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
    @ExceptionHandler(IDNotFoundException.class)
    public ResponseEntity<ResponseStructure<String>> handleIDNotFoundException (IDNotFoundException exception)
    {
        ResponseStructure <String> response=new ResponseStructure<>();
        response.setMessage("FAILURE");
        response.setData(exception.getMessage());
        response.setStatus(HttpStatus.NOT_FOUND.value());

        return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(NORecordFoundException.class)
    public ResponseEntity<ResponseStructure<String>> handleNoRecordFoundException (NORecordFoundException exception)
    {
        ResponseStructure<String> response = new ResponseStructure<>();
        response.setMessage("FAILURE");
        response.setData(exception.getMessage());
        response.setStatus(HttpStatus.NOT_FOUND.value());

        return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.NOT_FOUND);

    }
}

package com.VehiclesServiceManagment.ExceptionLayer;

public class NORecordFoundException extends RuntimeException{

    public NORecordFoundException (String message)
    {
        super(message);
    }
}

package com.VehiclesServiceManagment.ExceptionLayer;

public class IDNotFoundException extends RuntimeException{
    public IDNotFoundException (String message)
    {
        super(message);
    }

}

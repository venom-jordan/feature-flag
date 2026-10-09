package com.Switchly.api.Exception;

public class ConflictException extends RuntimeException{
    public ConflictException(String message){
        super(message);
    }
}

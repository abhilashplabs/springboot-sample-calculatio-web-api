package com.example.demo.exception;

public class MethodArgumentNotFoundException extends RuntimeException{
    public MethodArgumentNotFoundException(String message){
        super (message);
    }
}

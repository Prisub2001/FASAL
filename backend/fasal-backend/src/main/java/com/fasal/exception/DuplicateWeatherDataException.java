package com.fasal.exception;

public class DuplicateWeatherDataException extends RuntimeException {
    public DuplicateWeatherDataException(String message){
        super(message);
    }
}

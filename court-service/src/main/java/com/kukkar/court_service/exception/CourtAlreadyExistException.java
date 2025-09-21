package com.kukkar.court_service.exception;

public class CourtAlreadyExistException extends RuntimeException {

    public CourtAlreadyExistException(String message){
        super(message);
    }
    
}

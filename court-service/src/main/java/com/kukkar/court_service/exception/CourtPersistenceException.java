package com.kukkar.court_service.exception;

public class CourtPersistenceException extends RuntimeException{

    public CourtPersistenceException(String message,Throwable cause){
        super(message,cause);
    }
    
}

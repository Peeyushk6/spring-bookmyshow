package io.github.peeyushkumar.bookmyshow.common.exception;

import org.springframework.http.HttpStatus;

public class ConflictException extends ApiException{

    public ConflictException(String message){
        super(HttpStatus.CONFLICT, message);
    }
}

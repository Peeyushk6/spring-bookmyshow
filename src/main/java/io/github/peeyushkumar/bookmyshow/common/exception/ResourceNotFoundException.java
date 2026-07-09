package io.github.peeyushkumar.bookmyshow.common.exception;

import org.springframework.http.HttpStatus;

public class ResourceNotFoundException extends ApiException{

    public ResourceNotFoundException(String resource, Object id){
        super(
                HttpStatus.NOT_FOUND,
                String.format("%s not found with id %s", resource, id)
        );
    }
}

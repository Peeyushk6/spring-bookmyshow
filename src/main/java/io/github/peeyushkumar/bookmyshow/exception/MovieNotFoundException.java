package io.github.peeyushkumar.bookmyshow.exception;

public class MovieNotFoundException extends RuntimeException{
    public MovieNotFoundException(Long movieId){
        super("Movie Not found with id " + movieId);
    }
}

package com.example.digital_evm.Exceptions;

import org.apache.coyote.Response;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    //Exception handler method for duplicate adharNumber(username)
    @ExceptionHandler(DuplicateKeyException.class)
    public ResponseEntity<?> DuplicateKeyExceptionHandler(DuplicateKeyException e){
        return new ResponseEntity<>("Voter with this adharNumber is already exist!! please try different valid adharnumber!!",HttpStatus.CONFLICT);
    }

    //Exveption handler for Invalid Request such as UserNotFound etc etc
    @ExceptionHandler(InvalidRequestException.class)
    public ResponseEntity<?> InvalidRequestHandler(InvalidRequestException e){
        return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
    }

    //Exception handler method for POJO attributes VALIDATION
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidationException(MethodArgumentNotValidException e){
        String errorMessage = e.getBindingResult().getFieldError().getDefaultMessage();
        return new ResponseEntity<>(errorMessage,HttpStatus.BAD_REQUEST);
    }

    //Exception handler for API null response(whenever external Gemini sends null response
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<?> handleIllegalStateException(IllegalStateException e){
        return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_GATEWAY); //502
    }

    //Whenever the GEMINI API service is unavailabale
    @ExceptionHandler(RestClientResponseException.class)
    public ResponseEntity<?> handleRestClientResponseException(RestClientResponseException e){
        return new ResponseEntity<>(e.getResponseBodyAsString(),e.getStatusCode()); //send status code comes from the gemini server
    }

    //Whenever request for the gemini server failed due to network issue
    @ExceptionHandler(ResourceAccessException.class)
    public ResponseEntity<?> handleResourceAccessException(ResourceAccessException e){
        return new ResponseEntity<>("FAILED TO CONNECT WITH GEMINI API" + e.getMessage(),HttpStatus.GATEWAY_TIMEOUT);//504
    }

    //Username not found exception handler
    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<?> handleUserNotFoundException(UsernameNotFoundException e){
        return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
    }

    //Generic Exception Handler
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> ExceptionHandler(Exception e){
        return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
    }



}

package com.example.handleexceptionwithemployee.exceptionhandler;

import com.example.handleexceptionwithemployee.exception.ResourceNotFound;
import com.example.handleexceptionwithemployee.response.Response;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ResponseStatus(HttpStatus.BAD_REQUEST)
  @ExceptionHandler({MethodArgumentNotValidException.class})
  public Map<String, String> handleInvalidArgument(MethodArgumentNotValidException ex) {
    Map<String, String> errorMap = new HashMap<>();
    ex.getBindingResult().getFieldErrors().forEach(
        error -> errorMap.put(error.getField(), error.getDefaultMessage())
    );
    return errorMap;
  }

  @ExceptionHandler(ResourceNotFound.class)
  public ResponseEntity<Response> handleResourceNotFound(ResourceNotFound ex) {
    List<Object> employees = new ArrayList<>();
    Response response = new Response(ex.getMessage(), employees, false);
    return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
  }



}

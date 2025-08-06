package com.example.handleexceptionwithemployee.exception;

public class ResourceNotFound extends RuntimeException {

  public ResourceNotFound(String message) {
    super(message);
  }
}

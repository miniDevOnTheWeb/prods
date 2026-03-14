package com.example.demo.exception;

public class ResourceNotFoundException extends RuntimeException {

  public ResourceNotFoundException(String message) {
    super(message);
  }

  public ResourceNotFoundException(String resourceName, Long id) {
    super(String.format("%s con id %d no fue encontrado", resourceName, id));
  }
}

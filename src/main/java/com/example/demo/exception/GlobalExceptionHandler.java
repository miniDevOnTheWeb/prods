package com.example.demo.exception;

import com.example.demo.dto.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.ModelAndView;

import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {

  // ==================== Manejo para vistas (retorna ModelAndView)
  // ====================

  @ExceptionHandler(ResourceNotFoundException.class)
  @ResponseStatus(HttpStatus.NOT_FOUND)
  public ModelAndView handleResourceNotFound(ResourceNotFoundException ex, HttpServletRequest request) {
    ModelAndView mav = new ModelAndView("error");
    mav.addObject("status", 404);
    mav.addObject("error", "Recurso no encontrado");
    mav.addObject("message", ex.getMessage());
    mav.addObject("path", request.getRequestURI());
    return mav;
  }

  @ExceptionHandler(DuplicateResourceException.class)
  @ResponseStatus(HttpStatus.CONFLICT)
  public ModelAndView handleDuplicateResource(DuplicateResourceException ex, HttpServletRequest request) {
    ModelAndView mav = new ModelAndView("error");
    mav.addObject("status", 409);
    mav.addObject("error", "Recurso duplicado");
    mav.addObject("message", ex.getMessage());
    mav.addObject("path", request.getRequestURI());
    return mav;
  }

  @ExceptionHandler(BadRequestException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public ModelAndView handleBadRequest(BadRequestException ex, HttpServletRequest request) {
    ModelAndView mav = new ModelAndView("error");
    mav.addObject("status", 400);
    mav.addObject("error", "Solicitud inválida");
    mav.addObject("message", ex.getMessage());
    mav.addObject("path", request.getRequestURI());
    return mav;
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public ModelAndView handleValidationErrors(MethodArgumentNotValidException ex, HttpServletRequest request) {
    String message = ex.getBindingResult().getFieldErrors().stream()
        .map(FieldError::getDefaultMessage)
        .collect(Collectors.joining(", "));

    ModelAndView mav = new ModelAndView("error");
    mav.addObject("status", 400);
    mav.addObject("error", "Error de validación");
    mav.addObject("message", message);
    mav.addObject("path", request.getRequestURI());
    return mav;
  }

  @ExceptionHandler(Exception.class)
  @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
  public ModelAndView handleGenericException(Exception ex, HttpServletRequest request) {
    ModelAndView mav = new ModelAndView("error");
    mav.addObject("status", 500);
    mav.addObject("error", "Error interno del servidor");
    mav.addObject("message", "Ocurrió un error inesperado. Por favor, intente nuevamente.");
    mav.addObject("path", request.getRequestURI());
    return mav;
  }
}

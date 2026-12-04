package com.jagannivas.chickenshop.common;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.OffsetDateTime;
import java.util.*;
@RestControllerAdvice
public class ApiExceptionHandler{
 @ExceptionHandler(ResourceNotFoundException.class) @ResponseStatus(HttpStatus.NOT_FOUND)
 public Map<String,Object> notFound(ResourceNotFoundException ex){return body(HttpStatus.NOT_FOUND,ex.getMessage());}
 @ExceptionHandler(DuplicateResourceException.class) @ResponseStatus(HttpStatus.CONFLICT)
 public Map<String,Object> duplicate(DuplicateResourceException ex){return body(HttpStatus.CONFLICT,ex.getMessage());}
 @ExceptionHandler(MethodArgumentNotValidException.class) @ResponseStatus(HttpStatus.BAD_REQUEST)
 public Map<String,Object> validation(MethodArgumentNotValidException ex){
  Map<String,Object> response=body(HttpStatus.BAD_REQUEST,"Validation failed"); Map<String,String> errors=new LinkedHashMap<>();
  ex.getBindingResult().getFieldErrors().forEach(e->errors.put(e.getField(),e.getDefaultMessage()));response.put("errors",errors);return response;
 }
 @ExceptionHandler(IllegalArgumentException.class) @ResponseStatus(HttpStatus.BAD_REQUEST)
 public Map<String,Object> badRequest(IllegalArgumentException ex){return body(HttpStatus.BAD_REQUEST,ex.getMessage());}
 @ExceptionHandler(DataIntegrityViolationException.class) @ResponseStatus(HttpStatus.CONFLICT)
 public Map<String,Object> conflict(DataIntegrityViolationException ex){return body(HttpStatus.CONFLICT,"A record with the same unique value already exists");}
 private Map<String,Object> body(HttpStatus status,String message){Map<String,Object> m=new LinkedHashMap<>();m.put("timestamp",OffsetDateTime.now());m.put("status",status.value());m.put("error",status.getReasonPhrase());m.put("message",message);return m;}
}
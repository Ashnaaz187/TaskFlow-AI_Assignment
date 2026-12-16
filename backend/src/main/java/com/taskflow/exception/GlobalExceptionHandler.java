package com.taskflow.exception;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(IllegalArgumentException.class) ResponseEntity<?> badRequest(IllegalArgumentException e){return ResponseEntity.badRequest().body(body(400,e.getMessage()));}
 @ExceptionHandler(MethodArgumentNotValidException.class) ResponseEntity<?> validation(MethodArgumentNotValidException e){
  String message=e.getBindingResult().getFieldErrors().stream().map(x->x.getField()+": "+x.getDefaultMessage()).findFirst().orElse("Invalid request");
  return ResponseEntity.badRequest().body(body(400,message));
 }
 @ExceptionHandler(Exception.class) ResponseEntity<?> general(Exception e){return ResponseEntity.status(500).body(body(500,"An unexpected server error occurred"));}
 private Map<String,Object> body(int status,String message){return Map.of("timestamp",Instant.now().toString(),"status",status,"error",message);}
}

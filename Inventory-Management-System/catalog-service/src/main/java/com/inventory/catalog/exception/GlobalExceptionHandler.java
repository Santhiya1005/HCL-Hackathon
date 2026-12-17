package com.inventory.catalog.exception;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.List;
import java.util.stream.Collectors;
import com.inventory.catalog.dto.ApiErrorResponse;
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleResourceNotFound(ResourceNotFoundException exception){
        ApiErrorResponse response=new ApiErrorResponse(HttpStatus.NOT_FOUND.value(), exception.getMessage(),List.of());
        return new ResponseEntity<>(
                response,
                HttpStatus.NOT_FOUND
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleValidationException(MethodArgumentNotValidException exception){
        List<String> errors=exception.getBindingResult().getFieldErrors().stream().map(error -> error.getField()+" : "+error.getDefaultMessage()).collect(Collectors.toList());
        ApiErrorResponse response=new ApiErrorResponse(HttpStatus.BAD_REQUEST.value(),"Validation falied",errors);
        return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiErrorResponse> handleDataIntegrityViolationException(DataIntegrityViolationException exception){
        ApiErrorResponse response=new ApiErrorResponse(HttpStatus.CONFLICT.value(), "Cannot permanently delete this category because products are associated with it.",
                List.of());
        return new ResponseEntity<>(response,HttpStatus.CONFLICT);
    }
}
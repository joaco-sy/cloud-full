package ar.com.jconte.repartija.controller.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationExceptions(
                                                                          MethodArgumentNotValidException ex) {

        Map<String, Object> fieldErrors = new HashMap<>();

        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            Map<String, String> detail = new HashMap<>();
            detail.put("code", error.getCode());
            detail.put("message", error.getDefaultMessage());

            fieldErrors.put(error.getField(), detail);
        }

        Map<String, Object> response = new HashMap<>();
        response.put("errors", fieldErrors);

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> handleInvalidFormat(
                                                                   HttpMessageNotReadableException ex) {

        Map<String, Object> errorDetail = new HashMap<>();
        errorDetail.put("code", "INVALID_JSON");
        errorDetail.put("message", "Formato de JSON inválido");

        Map<String, Object> response = new HashMap<>();
        response.put("errors", Map.of("body", errorDetail));

        return ResponseEntity.badRequest().body(response);
    }
}

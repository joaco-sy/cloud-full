package ar.com.jconte.repartija.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import java.util.function.Function;

public abstract class BaseController {

    protected <T, R> ResponseEntity<?> createEntity(T request, Function<T, R> serviceMethod) {
        try {
            R response = serviceMethod.apply(request);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return errorResponse(e.getMessage());
        }
    }

    protected ResponseEntity<Map<String, String>> errorResponse(String message) {
        Map<String, String> error = new HashMap<>();
        error.put("error", message);
        return ResponseEntity.badRequest().body(error);
    }
}

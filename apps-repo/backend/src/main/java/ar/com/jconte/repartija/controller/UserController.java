package ar.com.jconte.repartija.controller;

import io.swagger.v3.oas.annotations.Operation;
import ar.com.jconte.repartija.utils.Messages;

import ar.com.jconte.repartija.dto.user.UserRequest;
import ar.com.jconte.repartija.dto.user.UserResponse;
import ar.com.jconte.repartija.service.UserService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController extends BaseController {
    @Autowired
    private UserService userService;

    @Operation(summary = Messages.USER_GET_ALL_SUMMARY, description = Messages.USER_GET_ALL)
    @GetMapping
    public List<UserResponse> getAllUsers() {
        return userService.getAllUsers().stream().map(userService::toDto).toList();
    }

    @Operation(summary = Messages.USER_CREATE_SUMMARY, description = Messages.USER_CREATE)
    @PostMapping
    public ResponseEntity<?> createUser(@Valid @RequestBody UserRequest userRequest) {
        return createEntity(userRequest, userService::createUser);
    }
}

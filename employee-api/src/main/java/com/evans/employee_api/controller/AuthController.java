package com.evans.employee_api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.evans.employee_api.model.LoginRequest;
import com.evans.employee_api.model.LoginResponse;
import com.evans.employee_api.service.AuthService;
import com.evans.employee_api.util.JwtUtil;


@CrossOrigin(origins = "http://localhost:4200")
@RestController  
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }



    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        if (!authService.authenticate(loginRequest.username(), loginRequest.password())) {
            return ResponseEntity.status(401).build();
        }

        String token = JwtUtil.generateToken(loginRequest.username());
        return ResponseEntity.ok(new LoginResponse(token, "ADMIN"));
    }
    
    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody LoginRequest request) {
        authService.register(request.username(), request.password());
        
        return ResponseEntity.status(201).build();
    }
    

}

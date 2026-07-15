package com.tarunpathak.expense_tracker.controller;

import com.tarunpathak.expense_tracker.dto.user.LoginResponseDto;
import com.tarunpathak.expense_tracker.dto.user.UserRequestDto;
import com.tarunpathak.expense_tracker.security.JwtService;
import com.tarunpathak.expense_tracker.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody @Validated UserRequestDto userRequestDto) {
        userService.registerUser(userRequestDto);

        return ResponseEntity.ok().body("User Registered successfully!");
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> loginUser(@RequestBody @Validated UserRequestDto userRequestDto) {
        LoginResponseDto loginResponseDto = userService.loginUser(userRequestDto);

        return ResponseEntity.ok().body(loginResponseDto);
    }
}

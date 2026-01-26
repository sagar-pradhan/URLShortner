package com.start.urlshortner.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.start.urlshortner.model.User;
import com.start.urlshortner.request.CreateUserRequest;
import com.start.urlshortner.response.ApiResponse;
import com.start.urlshortner.service.user.IUserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final IUserService userService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> registerUser(@RequestBody CreateUserRequest userRequest) {
        // Registration logic goes here
            User user = userService.registerUserByUsername(userRequest);
            return ResponseEntity.status(HttpStatus.CREATED)
                                  .body(new ApiResponse("Success","User registered successfully", user));
    }
}

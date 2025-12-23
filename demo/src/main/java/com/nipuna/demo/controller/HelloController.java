package com.nipuna.demo.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    /**
     * Protected endpoint - Returns greeting with authenticated username
     * Requires JWT token in Authorization header
     *
     * Usage in Postman:
     * GET http://localhost:8080/hello
     * Header: Authorization: Bearer YOUR_JWT_TOKEN
     */
    @GetMapping("/hello")
    public String sayHello() {
        // Get the currently authenticated user from SecurityContext
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        return "Hello " + username;
    }
}


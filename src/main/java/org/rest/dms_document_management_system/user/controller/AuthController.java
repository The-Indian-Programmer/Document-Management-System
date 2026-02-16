package org.rest.dms_document_management_system.user.controller;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {


    private AuthService authService;


    public AuthController(AuthService authService) {
        this.authService = authService;
    }

//    @PostMapping()
}

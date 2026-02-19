package org.rest.dms_document_management_system.module.auth.controller;


import jakarta.validation.Valid;
import org.rest.dms_document_management_system.common.ApiResponse;
import org.rest.dms_document_management_system.module.auth.dto.request.RegisterRequest;
import org.rest.dms_document_management_system.module.user.helper.ServiceReturnHandler;
import org.rest.dms_document_management_system.module.auth.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {


    private AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<?>> registerUser(@Valid @RequestBody RegisterRequest registerRequest) {
        ServiceReturnHandler serviceReturnHandler = authService.registerUser(registerRequest);
        if (!serviceReturnHandler.isStatus()) {
            return ResponseEntity.status(serviceReturnHandler.getStatusCode()).body(new ApiResponse<>(false, serviceReturnHandler.getMessage(), serviceReturnHandler.getStatusCode()));
        }
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true, "User Registered", 200, serviceReturnHandler.getData() ));
    }

}

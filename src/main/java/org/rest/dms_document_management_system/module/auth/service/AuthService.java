package org.rest.dms_document_management_system.module.auth.service;


import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.rest.dms_document_management_system.module.auth.dto.request.RegisterRequest;
import org.rest.dms_document_management_system.module.user.helper.ServiceReturnHandler;
import org.rest.dms_document_management_system.module.user.repositoty.user.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Transactional
    public ServiceReturnHandler registerUser(@Valid RegisterRequest registerRequest) {
        try {
            if (userRepository.existsByUsername(registerRequest.getUserName()))  return ServiceReturnHandler.returnError("Username not available", HttpStatus.BAD_REQUEST.value());
            return ServiceReturnHandler.returnError("Something went wrong!!", HttpStatus.INTERNAL_SERVER_ERROR.value());

        } catch (Exception e) {
            e.printStackTrace();
            return ServiceReturnHandler.returnError("Something went wrong!!", HttpStatus.INTERNAL_SERVER_ERROR.value());
        }
    }
}

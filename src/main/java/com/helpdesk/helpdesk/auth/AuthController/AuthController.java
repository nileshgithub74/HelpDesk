
package com.helpdesk.helpdesk.auth.AuthController;

import com.helpdesk.helpdesk.auth.AuthDTO.LoginRequestDTO;
import com.helpdesk.helpdesk.auth.AuthDTO.LoginResponseDTO;
import com.helpdesk.helpdesk.auth.AuthService.AuthServiceImpl;
import com.helpdesk.helpdesk.user.dto.UserRequestDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthServiceImpl authService;

    // User Registration
    @PostMapping("/register")
    public ResponseEntity<LoginResponseDTO> register(
            @Valid @RequestBody UserRequestDTO request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(authService.register(request));
    }

    // User Login
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @Valid @RequestBody LoginRequestDTO request) {

        return ResponseEntity.ok(
                authService.login(request)
        );
    }
}

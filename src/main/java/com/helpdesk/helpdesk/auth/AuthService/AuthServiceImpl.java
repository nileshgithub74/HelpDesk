package com.helpdesk.helpdesk.auth.AuthService;

import com.helpdesk.helpdesk.auth.AuthDTO.LoginRequestDTO;
import com.helpdesk.helpdesk.auth.AuthDTO.LoginResponseDTO;
import com.helpdesk.helpdesk.auth.authSecurity.JwtService;
import com.helpdesk.helpdesk.user.dto.UserRequestDTO;
import com.helpdesk.helpdesk.user.dto.UserResponseDTO;
import com.helpdesk.helpdesk.user.entity.User;
import com.helpdesk.helpdesk.user.enums.UserRole;
import com.helpdesk.helpdesk.user.enums.UserStatus;
import com.helpdesk.helpdesk.user.mapper.UserMapper;
import com.helpdesk.helpdesk.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements authService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;

    @Override
    public LoginResponseDTO register(UserRequestDTO request) {

        String email = request.getEmail()
                .trim()
                .toLowerCase(Locale.ROOT);

        // Check if email already exists
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                    "Email is already registered"
            );
        }

        // Create user
        User user = new User();

        user.setFirstname(request.getFirstname().trim());
        user.setLastname(request.getLastname().trim());
        user.setEmail(email);

        // Encrypt password
        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        // Assign default role
        user.setRole(UserRole.CUSTOMER);

        // Assign default status
        user.setStatus(UserStatus.ACTIVE);

        // Save user
        User savedUser = userRepository.save(user);

        // Generate token
        UserDetails userDetails =
                org.springframework.security.core.userdetails.User
                        .withUsername(savedUser.getEmail())
                        .password(savedUser.getPassword())
                        .authorities(
                                "ROLE_" + savedUser.getRole().name()
                        )
                        .build();

        String token = jwtService.generateToken(userDetails);

        return buildResponse(savedUser, token, "Register successFully");
    }


    @Override
    public LoginResponseDTO login(LoginRequestDTO request) {

        String email = request.getEmail()
                .trim()
                .toLowerCase(Locale.ROOT);

        // Authenticate user credentials
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        email,
                        request.getPassword()
                )
        );

        // Fetch user
        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found")
                );

        // Create UserDetails
        UserDetails userDetails =
                org.springframework.security.core.userdetails.User
                        .withUsername(user.getEmail())
                        .password(user.getPassword())
                        .authorities(
                                "ROLE_" + user.getRole().name()
                        )
                        .build();

        // Generate JWT
        String token = jwtService.generateToken(userDetails);

        return buildResponse(user, token, "Login successfully");
    }

    private LoginResponseDTO buildResponse(User user, String token, String message) {

        UserResponseDTO userResponse = UserMapper.EntitytoResponse(user);

        return new LoginResponseDTO(
                message,
                userResponse,
                token,
                "Bearer",
                jwtService.getExpirationMs()

        );
    }
}

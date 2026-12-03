
package com.helpdesk.helpdesk.auth.AuthService;

import com.helpdesk.helpdesk.auth.AuthDTO.LoginRequestDTO;
import com.helpdesk.helpdesk.auth.AuthDTO.LoginResponseDTO;

import com.helpdesk.helpdesk.user.dto.UserRequestDTO;

public interface authService {

    LoginResponseDTO register(UserRequestDTO request);

    LoginResponseDTO login(LoginRequestDTO request);
}

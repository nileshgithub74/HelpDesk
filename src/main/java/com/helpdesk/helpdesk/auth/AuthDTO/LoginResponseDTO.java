package com.helpdesk.helpdesk.auth.AuthDTO;

import com.helpdesk.helpdesk.user.dto.UserResponseDTO;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponseDTO {

    private String message;
    private UserResponseDTO user;
    private String accessToken;
    private String tokenType;
    private long expireIn;


}
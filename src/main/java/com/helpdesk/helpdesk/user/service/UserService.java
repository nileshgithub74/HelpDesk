package com.helpdesk.helpdesk.user.service;

import com.helpdesk.helpdesk.user.dto.UserRequestDTO;
import com.helpdesk.helpdesk.user.dto.UserResponseDTO;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;



public interface UserService {

    Page<UserResponseDTO> getAllUsers(int page, int size, String sortBy, String direction);

    UserResponseDTO createUsers(@Valid UserRequestDTO userRequestDTO);

    UserResponseDTO findUserById(Long id);

    UserResponseDTO updateUsers(Long Id, UserRequestDTO requestDTO);

    UserResponseDTO deletedUser(Long id);

    UserResponseDTO softDelete(Long id);
}

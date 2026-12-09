package com.EnRenta_Back.service;

import com.EnRenta_Back.dto.LoginRequestDTO;
import com.EnRenta_Back.dto.UserRequestDTO;
import com.EnRenta_Back.dto.UserResponseDTO;

import java.util.List;

public interface IUserService {

    UserResponseDTO findById(Long id);
    UserResponseDTO findByEmail(String email);
    List<UserResponseDTO> findAll();
    UserResponseDTO register(UserRequestDTO request);
    void resendConfirmationEmail(String email);
    UserResponseDTO login(LoginRequestDTO login);
    UserResponseDTO update(Long id, UserRequestDTO request);
    UserResponseDTO changeUserRole(Long id, String newRole);
    void delete(Long id);


}

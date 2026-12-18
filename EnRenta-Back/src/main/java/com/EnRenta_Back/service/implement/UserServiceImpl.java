package com.EnRenta_Back.service.implement;

import com.EnRenta_Back.configuration.JwtService;
import com.EnRenta_Back.dto.LoginRequestDTO;
import com.EnRenta_Back.dto.UserRequestDTO;
import com.EnRenta_Back.dto.UserResponseDTO;
import com.EnRenta_Back.entity.Role;
import com.EnRenta_Back.entity.User;
import com.EnRenta_Back.mapper.UserMapper;
import com.EnRenta_Back.repository.IUserRepository;
import com.EnRenta_Back.service.IUserService;
import com.EnRenta_Back.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import net.bytebuddy.implementation.bytecode.Throw;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor
public class UserServiceImpl implements IUserService {

    private final IUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final EmailService emailService;
    private final JwtService jwtService;


    //Getters
    @Override
    public UserResponseDTO findById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ese id."));
        return userMapper.toResponseDTO(user);
    }

    @Override
    public UserResponseDTO findByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ese email: " + email));
        return userMapper.toResponseDTO(user);
    }

    @Override
    public List<UserResponseDTO> findAll() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(userMapper::toResponseDTO)
                .toList();
    }

    //Setters
    @Override
    public UserResponseDTO register(UserRequestDTO request) {

        //Verificamos que el mail no este registrado
        if(userRepository.existsByEmail(request.getEmail().toLowerCase().trim())) {
            throw new IllegalArgumentException("El email existe en el sistema");
        }

        //Encriptamos contraseña
        User newUser = userMapper.toEntity(request);

        newUser.setEmail(request.getEmail().toLowerCase().trim());
        newUser.setPassword(passwordEncoder.encode(request.getPassword()));
        if(newUser.getRole() == null){
            newUser.setRole(Role.USER);
        }


        User savedUser = userRepository.save(newUser);

        emailService.sendRegistrationConfirmation(savedUser.getEmail(), savedUser.getFirstName());

        return userMapper.toResponseDTO(savedUser);

    }

    @Override
    public void resendConfirmationEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontró un usuario con ese email: " + email));

        // Reutilizamos el servicio de correo con los datos del usuario
        emailService.sendRegistrationConfirmation(user.getEmail(), user.getFirstName());
    }

    public UserResponseDTO login(LoginRequestDTO login) {
        User user = userRepository.findByEmail(login.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ese email: " + login.getEmail()));
        if(!passwordEncoder.matches(login.getPassword(), user.getPassword())){
            throw new RuntimeException("Contraseña incorrecta.");
        }

        UserResponseDTO response = userMapper.toResponseDTO(user);
        response.setToken(jwtService.generateToken(user));
        return response;
    }

    //Put
    @Override
    public UserResponseDTO update(Long id, UserRequestDTO request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("El id del usuario no existe"));

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail().toLowerCase().trim());

        if(request.getPassword() != null && !request.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        User updateUser = userRepository.save(user);
        return userMapper.toResponseDTO(updateUser);
    }

    @Override
    public UserResponseDTO changeUserRole (Long id, String newRole) {

      User user = userRepository.findById(id)
              .orElseThrow(() -> new ResourceNotFoundException("El id del usuario no existe"));
      Role roleEnum = Role.valueOf(newRole.toUpperCase());
      user.setRole(roleEnum);

      User updateUser = userRepository.save(user);

      return userMapper.toResponseDTO(updateUser);

    }

    //Delete
    @Override
    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("Usuario no encontrado con id: " + id);
        }
        userRepository.deleteById(id);
    }
}

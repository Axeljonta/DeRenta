package com.EnRenta_Back.controller;

import com.EnRenta_Back.dto.LoginRequestDTO;
import com.EnRenta_Back.dto.UserRequestDTO;
import com.EnRenta_Back.dto.UserResponseDTO;
import com.EnRenta_Back.service.IUserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class UserController {

    @Autowired
    private final IUserService userService;



    //GET
    @GetMapping("/allUsers")
    public ResponseEntity<List<UserResponseDTO>> findAll(){
        return ResponseEntity.ok(userService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> findById(@PathVariable Long id){
        return ResponseEntity.ok(userService.findById(id));
    }

    @GetMapping("/email")
    public ResponseEntity<UserResponseDTO> findByEmail(@RequestParam String email){
        return ResponseEntity.ok(userService.findByEmail(email));
    }

    //POST
    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(@Valid @RequestBody UserRequestDTO user){
        UserResponseDTO registerUser = userService.register(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(registerUser);
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponseDTO> login(@Valid @RequestBody LoginRequestDTO login){
        return ResponseEntity.ok(userService.login(login));
    }

    @PostMapping("/resend-confirmation")
    public ResponseEntity<String> resendConfirmation(@RequestParam String email) {
        userService.resendConfirmationEmail(email);
        return ResponseEntity.ok("Correo de confirmación reenviado exitosamente.");
    }

    //PUT
    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> update(@PathVariable Long id,@Valid @RequestBody UserRequestDTO user){
        UserResponseDTO updateUser = userService.update(id, user);
        return ResponseEntity.status(HttpStatus.CREATED).body(updateUser);
    }

    //PATCH
    @PatchMapping("/{id}/role")
    public ResponseEntity<UserResponseDTO> updateRole(
            @PathVariable Long id,
            @RequestBody Map<String,String> body){

        String newRole = body.get("role");
        UserResponseDTO updatedUser = userService.changeUserRole(id, newRole);
        return ResponseEntity.ok(updatedUser);

    }

    //DELETE
    @DeleteMapping
    public ResponseEntity<Void> delete(@PathVariable Long id){
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

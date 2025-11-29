package com.nextmatch.backend.controller;

import com.nextmatch.backend.model.User;
import com.nextmatch.backend.repository.UserRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping
    public List<UserResponse> getUsers() {
        return userRepository.findAll().stream().map(UserResponse::from).toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse createUser(@Valid @RequestBody CreateUserRequest request) {
        if (userRepository.existsByCorreo(request.getCorreo())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El correo ya está registrado");
        }
        User user = new User(
                null,
                request.getNombre(),
                request.getCorreo(),
                passwordEncoder.encode(request.getClave()),
                request.getDireccion()
        );
        return UserResponse.from(userRepository.save(user));
    }

    @GetMapping("/{id}")
    public UserResponse getUser(@PathVariable String id) {
        return userRepository.findById(id)
                .map(UserResponse::from)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
    }

    @PutMapping("/{id}")
    public UserResponse updateUser(@PathVariable String id, @Valid @RequestBody UpdateUserRequest request) {
        User existing = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
        existing.setNombre(request.getNombre());
        existing.setDireccion(request.getDireccion());
        return UserResponse.from(userRepository.save(existing));
    }

    static class CreateUserRequest {
        @NotBlank
        private String nombre;
        @Email
        private String correo;
        @NotBlank
        private String clave;
        @NotBlank
        private String direccion;

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public String getCorreo() {
            return correo;
        }

        public void setCorreo(String correo) {
            this.correo = correo;
        }

        public String getClave() {
            return clave;
        }

        public void setClave(String clave) {
            this.clave = clave;
        }

        public String getDireccion() {
            return direccion;
        }

        public void setDireccion(String direccion) {
            this.direccion = direccion;
        }
    }

    static class UpdateUserRequest {
        @NotBlank
        private String nombre;
        @NotBlank
        private String direccion;

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public String getDireccion() {
            return direccion;
        }

        public void setDireccion(String direccion) {
            this.direccion = direccion;
        }
    }

    static class UserResponse {
        private String id;
        private String nombre;
        private String correo;
        private String direccion;

        public UserResponse(String id, String nombre, String correo, String direccion) {
            this.id = id;
            this.nombre = nombre;
            this.correo = correo;
            this.direccion = direccion;
        }

        public static UserResponse from(User user) {
            return new UserResponse(user.getId(), user.getNombre(), user.getCorreo(), user.getDireccion());
        }

        public String getId() {
            return id;
        }

        public String getNombre() {
            return nombre;
        }

        public String getCorreo() {
            return correo;
        }

        public String getDireccion() {
            return direccion;
        }
    }
}

package com.nextmatch.backend.controller;

import com.nextmatch.backend.model.Team;
import com.nextmatch.backend.repository.TeamRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/teams")
public class TeamController {

    private final TeamRepository teamRepository;

    public TeamController(TeamRepository teamRepository) {
        this.teamRepository = teamRepository;
    }

    private String getAuthenticatedUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuario no autenticado");
        }
        // Assuming the principal is the User's ID (String)!
        return (String) authentication.getPrincipal();
    }

    @GetMapping
    public List<Team> getTeams() {
        return teamRepository.findAll();
    }

    @GetMapping("/my")
    @PreAuthorize("isAuthenticated()")
    public List<Team> getMyTeams() {
        String userId = getAuthenticatedUserId();
        return teamRepository.findByUserId(userId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("isAuthenticated()")
    public Team createTeam(@Valid @RequestBody TeamRequest request) {
        String userId = getAuthenticatedUserId();
        Team newTeam = request.toEntity();
        newTeam.setUserId(userId); // Set the userId from the authenticated user
        return teamRepository.save(newTeam);
    }

    @GetMapping("/{id}")
    public Team getTeam(@PathVariable String id) {
        return teamRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Equipo no encontrado"));
    }

    @PutMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public Team updateTeam(@PathVariable String id, @Valid @RequestBody TeamRequest request) {
        Team existing = getTeam(id);
        String userId = getAuthenticatedUserId();

        if (!Objects.equals(existing.getUserId(), userId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No tienes permiso para editar este equipo");
        }

        existing.setNombre(request.getNombre());
        existing.setCiudad(request.getCiudad());
        existing.setNivel(request.getNivel());
        existing.setContacto(request.getContacto());
        existing.setDescripcion(request.getDescripcion());
        return teamRepository.save(existing);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("isAuthenticated()")
    public void deleteTeam(@PathVariable String id) {
        Team existing = getTeam(id);
        String userId = getAuthenticatedUserId();

        if (!Objects.equals(existing.getUserId(), userId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No tienes permiso para eliminar este equipo");
        }

        teamRepository.delete(existing);
    }

    static class TeamRequest {
        @NotBlank
        private String nombre;
        @NotBlank
        private String ciudad;
        @NotBlank
        private String nivel;
        @NotBlank
        private String contacto;
        private String descripcion;
        // userId is no longer part of the request body for security

        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
        public String getCiudad() { return ciudad; }
        public void setCiudad(String ciudad) { this.ciudad = ciudad; }
        public String getNivel() { return nivel; }
        public void setNivel(String nivel) { this.nivel = nivel; }
        public String getContacto() { return contacto; }
        public void setContacto(String contacto) { this.contacto = contacto; }
        public String getDescripcion() { return descripcion; }
        public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

        Team toEntity() {
            // userId is set by the controller, not from the request
            return new Team(null, nombre, ciudad, nivel, contacto, descripcion, null);
        }
    }
}

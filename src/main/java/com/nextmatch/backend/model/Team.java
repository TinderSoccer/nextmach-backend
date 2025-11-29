package com.nextmatch.backend.model;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "teams")
public class Team {

    @Id
    private String id;
    private String nombre;
    private String ciudad;
    private String nivel;
    private String contacto;
    private String descripcion;
    private String userId; // New field for user ID

    @CreatedDate
    private Instant createdAt;

    @LastModifiedDate
    private Instant updatedAt;

    public Team() {
    }

    public Team(String id, String nombre, String ciudad, String nivel, String contacto, String descripcion, String userId) {
        this.id = id;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.nivel = nivel;
        this.contacto = contacto;
        this.descripcion = descripcion;
        this.userId = userId; // Initialize new field
    }

    // getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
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
    public String getUserId() { return userId; } // Getter for userId
    public void setUserId(String userId) { this.userId = userId; } // Setter for userId
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}

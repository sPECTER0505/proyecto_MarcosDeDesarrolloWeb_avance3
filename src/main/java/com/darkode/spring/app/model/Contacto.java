package com.darkode.spring.app.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Table(name = "contactos")
public class Contacto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 100)
    private String nombre;

    @NotBlank(message = "El celular es obligatorio")
    @Size(min = 9, max = 15)
    private String celular;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "Debe ser un email válido")
    private String email;

    @NotBlank(message = "El mensaje no puede estar vacío")
    @Size(min = 10, max = 1000)
    @Column(columnDefinition = "TEXT")
    private String mensaje;

    private LocalDateTime fechaEnvio;

    @PrePersist
    protected void onEnvio() {
        fechaEnvio = LocalDateTime.now();
    }

    // --- Constructores, Getters y Setters ---

    public Contacto() {
    }

    // Getters
    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCelular() { return celular; }
    public String getEmail() { return email; }
    public String getMensaje() { return mensaje; }
    public LocalDateTime getFechaEnvio() { return fechaEnvio; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCelular(String celular) { this.celular = celular; }
    public void setEmail(String email) { this.email = email; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
    public void setFechaEnvio(LocalDateTime fechaEnvio) { this.fechaEnvio = fechaEnvio; }
}
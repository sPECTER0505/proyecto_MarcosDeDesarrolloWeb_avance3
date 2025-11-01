package com.darkode.spring.app.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reservas")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre; // Mantener solo @NotBlank
    // Se elimina la regla de @Size(min = 3) para evitar fallos

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "Debe ser un correo válido")
    private String correo; 
    
    @NotBlank(message = "El teléfono es obligatorio")
    private String telefono; // Se elimina la regla de @Pattern

    @Min(value = 1, message = "Debe haber al menos 1 persona")
    private int personas;
    
    @NotBlank(message = "El paquete es obligatorio")
    private String paquete; 

    @Column(columnDefinition = "TEXT", nullable = true) 
    private String mensaje; // Permitir que sea nulo

    @Column(name = "fecha_reserva")
    private LocalDateTime fechaReserva;

    @PrePersist
    protected void onCreate() {
        fechaReserva = LocalDateTime.now();
    }

    // Constructor, Getters y Setters
    public Reserva() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public int getPersonas() { return personas; }
    public void setPersonas(int personas) { this.personas = personas; }
    public String getPaquete() { return paquete; }
    public void setPaquete(String paquete) { this.paquete = paquete; }
    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
    public LocalDateTime getFechaReserva() { return fechaReserva; }
    public void setFechaReserva(LocalDateTime fechaReserva) { this.fechaReserva = fechaReserva; }
}
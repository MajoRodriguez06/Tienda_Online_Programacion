package com.example.tienda.dto;

public class ClienteDTO {
    private Long id;
    private String nombre;
    private String email;
    private DireccionDTO direccion;

    public ClienteDTO(Long id, String nombre, String email, DireccionDTO direccion) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.direccion = direccion;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public DireccionDTO getDireccion() {
        return direccion;
    }
}

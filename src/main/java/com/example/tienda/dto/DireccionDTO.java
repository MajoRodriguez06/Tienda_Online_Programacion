package com.example.tienda.dto;

public class DireccionDTO {
    private Long id;
    private String calle;
    private String ciudad;
    private String pais;
    private String zip;

    public DireccionDTO(Long id, String calle, String ciudad, String pais, String zip) {
        this.id = id;
        this.calle = calle;
        this.ciudad = ciudad;
        this.pais = pais;
        this.zip = zip;
    }

    public Long getId() {
        return id;
    }

    public String getCalle() {
        return calle;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getPais() {
        return pais;
    }

    public String getZip() {
        return zip;
    }
}

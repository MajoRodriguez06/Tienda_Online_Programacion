package com.example.tienda.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "clientes")
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String nombre;

    @Column(nullable=false, unique=true)
    private String email;

    @OneToOne(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Direccion direccion;

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Pedido> pedidos = new ArrayList<>();

    // getters / setters
    public Long getId(){return id;}
    public void setId(Long id){this.id = id;}
    public String getNombre(){return nombre;}
    public void setNombre(String nombre){this.nombre = nombre;}
    public String getEmail(){return email;}
    public void setEmail(String email){this.email = email;}
    public Direccion getDireccion(){return direccion;}
    public void setDireccion(Direccion d){ this.direccion = d; if (d != null) d.setCliente(this); }
    public List<Pedido> getPedidos(){return pedidos;}
    public void addPedido(Pedido p){ pedidos.add(p); p.setCliente(this); }
    public void removePedido(Pedido p){ pedidos.remove(p); p.setCliente(null); }
}

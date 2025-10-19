package com.example.tienda.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class PedidoDTO {
    private Long id;
    private Long clienteId;
    private LocalDateTime fecha;
    private String estado;
    private BigDecimal total;
    private List<ItemPedidoDTO> items;

    public PedidoDTO(Long id, Long clienteId, LocalDateTime fecha, String estado, BigDecimal total, List<ItemPedidoDTO> items) {
        this.id = id;
        this.clienteId = clienteId;
        this.fecha = fecha;
        this.estado = estado;
        this.total = total;
        this.items = items;
    }

    public Long getId() {
        return id;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public String getEstado() {
        return estado;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public List<ItemPedidoDTO> getItems() {
        return items;
    }
}

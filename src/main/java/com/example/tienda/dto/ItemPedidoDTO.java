package com.example.tienda.dto;

import java.math.BigDecimal;

public class ItemPedidoDTO {
    private Long productoId;
    private Integer cantidad;
    private BigDecimal precioUnitario;

    public ItemPedidoDTO(Long productoId, Integer cantidad, BigDecimal precioUnitario) {
        this.productoId = productoId;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public Long getProductoId() {
        return productoId;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }
}

package com.example.tienda.service;

import com.example.tienda.model.*;
import com.example.tienda.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.List;

@Service
public class TiendaService {
    private final ClienteRepository clienteRepo;
    private final ProductoRepository productoRepo;
    private final CategoriaRepository categoriaRepo;
    private final PedidoRepository pedidoRepo;
    private final ItemPedidoRepository itemRepo;

    public TiendaService(ClienteRepository clienteRepo, ProductoRepository productoRepo,
                        CategoriaRepository categoriaRepo, PedidoRepository pedidoRepo,
                        ItemPedidoRepository itemRepo){
        this.clienteRepo = clienteRepo;
        this.productoRepo = productoRepo;
        this.categoriaRepo = categoriaRepo;
        this.pedidoRepo = pedidoRepo;
        this.itemRepo = itemRepo;
    }

    @Transactional
    public Cliente crearClienteConDireccion(Cliente cliente){
        // direccion cascade en Cliente hará persistir la direccion
        return clienteRepo.save(cliente);
    }

    @Transactional
    public Producto crearProducto(Producto p){ return productoRepo.save(p); }

    @Transactional
    public Categoria crearOEncontrarCategoria(String nombre){
        Optional<Categoria> categoriaOpt = categoriaRepo.findByNombre(nombre);
        if (!categoriaOpt.isPresent()) {
            Categoria c = new Categoria();
            c.setNombre(nombre);
            return categoriaRepo.save(c);
        } else {
            return categoriaOpt.get();
        }
    }

    @Transactional
    public Producto asignarCategoriasAProducto(Long productoId, List<String> nombres){
        Optional<Producto> productoOpt = productoRepo.findById(productoId);
        if (!productoOpt.isPresent()) {
            throw new RuntimeException("Producto no encontrado");
        }
        Producto p = productoOpt.get();
        for(String n: nombres){
            Categoria c = crearOEncontrarCategoria(n);
            p.addCategoria(c);
        }
        return productoRepo.save(p);
    }

    @Transactional
    public Pedido crearPedido(Long clienteId, List<ItemPedido> items){
        Optional<Cliente> clienteOpt = clienteRepo.findById(clienteId);
        if (!clienteOpt.isPresent()) {
            throw new RuntimeException("Cliente no encontrado");
        }
        Cliente cliente = clienteOpt.get();
        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setFecha(LocalDateTime.now());
        pedido.setEstado("NUEVO");
        BigDecimal total = BigDecimal.ZERO;

        for(ItemPedido it : items){
            Optional<Producto> prodOpt = productoRepo.findById(it.getProducto().getId());
            if (!prodOpt.isPresent()) {
                throw new RuntimeException("Producto no encontrado");
            }
            Producto prod = prodOpt.get();
            if(prod.getStock() < it.getCantidad()){
                throw new IllegalArgumentException("Stock insuficiente para producto " + prod.getId());
            }
            // decrement stock
            prod.setStock(prod.getStock() - it.getCantidad());
            productoRepo.save(prod);

            it.setPedido(pedido);
            it.setPrecioUnitario(prod.getPrecio());
            total = total.add(prod.getPrecio().multiply(BigDecimal.valueOf(it.getCantidad())));
            pedido.addItem(it);
        }
        pedido.setTotal(total);
        return pedidoRepo.save(pedido);
    }

    @Transactional(readOnly = true)
    public Optional<com.example.tienda.dto.PedidoDTO> obtenerPedidoDTO(Long id){
        return pedidoRepo.findWithItemsById(id).map(p -> {
            List<com.example.tienda.dto.ItemPedidoDTO> items = p.getItems().stream().map(it ->
                new com.example.tienda.dto.ItemPedidoDTO(it.getProducto().getId(), it.getCantidad(), it.getPrecioUnitario())
            ).collect(java.util.stream.Collectors.toList());
            return new com.example.tienda.dto.PedidoDTO(p.getId(), p.getCliente().getId(), p.getFecha(), p.getEstado(), p.getTotal(), items);
        });
    }

    @Transactional
    public Pedido cambiarEstadoPedido(Long id, String estado){
        Optional<Pedido> pedidoOpt = pedidoRepo.findById(id);
        if (!pedidoOpt.isPresent()) {
            throw new RuntimeException("Pedido no encontrado");
        }
        Pedido p = pedidoOpt.get();
        p.setEstado(estado);
        return pedidoRepo.save(p);
    }
}

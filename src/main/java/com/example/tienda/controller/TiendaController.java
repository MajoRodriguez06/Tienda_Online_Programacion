package com.example.tienda.controller;

import com.example.tienda.model.*;
import com.example.tienda.dto.*;
import com.example.tienda.repository.*;
import com.example.tienda.service.TiendaService;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class TiendaController {
    private final TiendaService service;
    private final ProductoRepository productoRepo;

    public TiendaController(TiendaService service, ClienteRepository clienteRepo, ProductoRepository productoRepo, CategoriaRepository categoriaRepo, PedidoRepository pedidoRepo){
        this.service = service;
        this.productoRepo = productoRepo;
    }

    @PostMapping("/clientes")
    public ResponseEntity<ClienteDTO> crearCliente(@RequestBody Cliente cliente){
        Cliente saved = service.crearClienteConDireccion(cliente);
        DireccionDTO direccionDto = saved.getDireccion() != null ? new DireccionDTO(saved.getDireccion().getId(), saved.getDireccion().getCalle(), saved.getDireccion().getCiudad(), saved.getDireccion().getPais(), saved.getDireccion().getZip()) : null;
        ClienteDTO dto = new ClienteDTO(saved.getId(), saved.getNombre(), saved.getEmail(), direccionDto);
        return ResponseEntity.created(URI.create("/api/clientes/" + saved.getId())).body(dto);
    }

    @PostMapping("/productos")
    public ResponseEntity<ProductoDTO> crearProducto(@RequestBody ProductoDTO dto){
        Producto p = new Producto();
        p.setNombre(dto.getNombre());
        p.setPrecio(dto.getPrecio());
        p.setStock(dto.getStock());
        Producto saved = service.crearProducto(p);
        return ResponseEntity.created(URI.create("/api/productos/" + saved.getId()))
                .body(new ProductoDTO(saved.getId(), saved.getNombre(), saved.getPrecio(), saved.getStock()));
    }

    @PostMapping("/productos/{id}/categorias")
    public ResponseEntity<ProductoDTO> asignarCategorias(@PathVariable Long id, @RequestBody List<String> nombres){
        Producto p = service.asignarCategoriasAProducto(id, nombres);
        return ResponseEntity.ok(new ProductoDTO(p.getId(), p.getNombre(), p.getPrecio(), p.getStock()));
    }

    @PostMapping("/clientes/{clienteId}/pedidos")
    public ResponseEntity<?> crearPedido(@PathVariable Long clienteId, @RequestBody List<ItemPedidoDTO> itemsDto){
        // map DTO -> Entity Items
        List<ItemPedido> items = itemsDto.stream().map(d -> {
            ItemPedido it = new ItemPedido();
            Producto prod = new Producto();
            prod.setId(d.getProductoId());
            it.setProducto(prod);
            it.setCantidad(d.getCantidad());
            it.setPrecioUnitario(d.getPrecioUnitario());
            return it;
        }).collect(Collectors.toList());

        try {
            Pedido creado = service.crearPedido(clienteId, items);
            return ResponseEntity.created(URI.create("/api/pedidos/" + creado.getId())).build();
        } catch (Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/pedidos/{id}")
    public ResponseEntity<PedidoDTO> getPedido(@PathVariable Long id){
        Optional<PedidoDTO> dto = service.obtenerPedidoDTO(id);
        return dto.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/productos")
    public ResponseEntity<?> listarProductos(@RequestParam(required = false) String categoria,
                                            @RequestParam(defaultValue = "0") int page,
                                            @RequestParam(defaultValue = "5") int size){
        if(categoria == null){
            return ResponseEntity.ok(productoRepo.findAll(PageRequest.of(page, size)));
        } else {
            return ResponseEntity.ok(productoRepo.findByCategoriasNombre(categoria, PageRequest.of(page, size)));
        }
    }

    @PutMapping("/pedidos/{id}/estado")
    public ResponseEntity<?> cambiarEstado(@PathVariable Long id, @RequestParam String valor){
        Pedido p = service.cambiarEstadoPedido(id, valor);
        return ResponseEntity.ok(p);
    }
}

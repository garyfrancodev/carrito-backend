package com.example.demo.controller;

import com.example.demo.model.Item;
import com.example.demo.service.CarritoService;
import com.example.demo.utils.ItemRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carrito")
@CrossOrigin(origins = "*")
public class CarritoController {

    private final CarritoService carritoService;

    public CarritoController(CarritoService carritoService) {
        this.carritoService = carritoService;
    }

    @PostMapping("/items")
    public ResponseEntity<String> agregarItem(@RequestBody ItemRequest request) {
        Item item = new Item(
                request.getNombre(),
                request.getPrecio(),
                request.getCantidad()
        );

        carritoService.agregarItem(item);
        return ResponseEntity.ok("Item agregado correctamente");
    }

    @GetMapping("/items")
    public ResponseEntity<List<Item>> obtenerItems() {
        return ResponseEntity.ok(carritoService.obtenerItems());
    }

    @GetMapping("/total")
    public ResponseEntity<Double> obtenerTotal() {
        return ResponseEntity.ok(carritoService.calcularTotal());
    }

    @GetMapping("/total-descuento")
    public ResponseEntity<Double> obtenerTotalConDescuento() {
        return ResponseEntity.ok(carritoService.calcularTotalConDescuento());
    }

    @DeleteMapping
    public ResponseEntity<String> vaciarCarrito() {
        carritoService.vaciarCarrito();
        return ResponseEntity.ok("Carrito vaciado correctamente");
    }
}

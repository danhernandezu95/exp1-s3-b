package com.exp1_s2_b.app1b.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exp1_s2_b.app1b.dto.OrdenCompraDTO;
import com.exp1_s2_b.app1b.dto.OrdenCompraResponseDTO;
import com.exp1_s2_b.app1b.dto.ProductoDTO;
import com.exp1_s2_b.app1b.service.OrdenCompraService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/mascotas")
public class OrdenCompraController {
    private final OrdenCompraService service;

    public OrdenCompraController(OrdenCompraService service) {
        this.service = service;
    }

    @GetMapping("/ordenes")
    public ResponseEntity<List<OrdenCompraDTO>> GetAllOrdenes() {
        return ResponseEntity.ok(service.GetAll());
    }

    @GetMapping("/ordenes/{id}")
    public ResponseEntity<OrdenCompraDTO> GetOrdenByID(@PathVariable String id) {
        return ResponseEntity.ok(service.GetByID(Integer.parseInt(id)));
    }

    @GetMapping("/productos")
    public ResponseEntity<List<ProductoDTO>> GetAllProductos() {
        return ResponseEntity.ok(service.GetProductos());
    }

    @GetMapping("/productos/{id}")
    public ResponseEntity<ProductoDTO> GetProductoByID(@PathVariable String id) {
        return ResponseEntity.ok(service.GetProductoByID(Integer.parseInt(id)));
    }

    @PostMapping("/crearorden")
    public ResponseEntity<OrdenCompraResponseDTO> CrearOrden (@Valid @RequestBody OrdenCompraResponseDTO request) {
        return ResponseEntity.ok(service.Create(request));
    }
}

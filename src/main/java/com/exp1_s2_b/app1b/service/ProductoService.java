package com.exp1_s2_b.app1b.service;

import java.util.ArrayList;
import java.util.List;

import com.exp1_s2_b.app1b.dto.ProductoDTO;

import org.springframework.stereotype.Service;

@Service
public class ProductoService {
    private List<ProductoDTO> productos = new ArrayList<>();

    public ProductoService() {
        productos.add(new ProductoDTO(0, "correa", 1000));
        productos.add(new ProductoDTO(1, "alimento", 30000));
        productos.add(new ProductoDTO(2, "shampoo", 2000));

    }

    public List<ProductoDTO> GetAll() {
        return productos;
    }

    public ProductoDTO GetByID(int id) {
        return productos.get(id);
    }

    public ProductoDTO Create(ProductoDTO nuevo) {
        productos.add(nuevo);
        return nuevo;
    }
    
}

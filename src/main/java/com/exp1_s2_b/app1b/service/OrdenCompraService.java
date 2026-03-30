package com.exp1_s2_b.app1b.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.exp1_s2_b.app1b.dto.OrdenCompraDTO;
import com.exp1_s2_b.app1b.dto.OrdenCompraResponseDTO;
import com.exp1_s2_b.app1b.dto.ProductoDTO;
import com.exp1_s2_b.app1b.dto.RegistroProductoDTO;

@Service
public class OrdenCompraService {
    private final RegistroProductoService registroProductoService;
    private final ProductoService productoService;
    private List<OrdenCompraDTO> ordenes = new ArrayList<>();

    public OrdenCompraService(RegistroProductoService registroProductoService, ProductoService productoService) {
        this.registroProductoService = registroProductoService;
        this.productoService = productoService;
        ordenes.add(new OrdenCompraDTO(0,
            registroProductoService.GetByOrdenCompraID(0),
            GetPrecioTotal(registroProductoService.GetByOrdenCompraID(0))));

        ordenes.add(new OrdenCompraDTO(1,
            registroProductoService.GetByOrdenCompraID(1),
            GetPrecioTotal(registroProductoService.GetByOrdenCompraID(1))));
            
        ordenes.add(new OrdenCompraDTO(2,
            registroProductoService.GetByOrdenCompraID(2),
            GetPrecioTotal(registroProductoService.GetByOrdenCompraID(2))));
    }

    public int GetPrecioTotal(List<RegistroProductoDTO> productos) {
        int ret = 0;
        for (RegistroProductoDTO item : productos) {
            ret += productoService.GetByID(item.getProductoID()).getPrecio() * item.getCantidad();
        }
        return ret;
    }

    public List<OrdenCompraDTO> GetAll() {
        return ordenes;
    }

    public OrdenCompraDTO GetByID(int id) {
        return ordenes.get(id);
    }

    public OrdenCompraResponseDTO Create (OrdenCompraResponseDTO nuevo) {
        for (RegistroProductoDTO item : nuevo.getProductos()) {
            registroProductoService.Create(item);
        }
        ordenes.add(new OrdenCompraDTO(nuevo.getId(), nuevo.getProductos(), nuevo.getTotal()));
        return nuevo;
    }

    public List<ProductoDTO> GetProductos() {
        return productoService.GetAll();
    }

    public ProductoDTO GetProductoByID(int id) {
        return productoService.GetByID(id);
    }
}

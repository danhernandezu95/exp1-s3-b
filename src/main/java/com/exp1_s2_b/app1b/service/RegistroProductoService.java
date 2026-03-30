package com.exp1_s2_b.app1b.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.exp1_s2_b.app1b.dto.RegistroProductoDTO;

@Service
public class RegistroProductoService {
    
    private List<RegistroProductoDTO> registros = new ArrayList<>();

    public RegistroProductoService() {
        registros.add(new RegistroProductoDTO(0, 0, 0, 1));
        registros.add(new RegistroProductoDTO(1, 0, 2, 2));

        registros.add(new RegistroProductoDTO(2, 1, 0, 2));
        registros.add(new RegistroProductoDTO(3, 1, 2, 2));

        registros.add(new RegistroProductoDTO(4, 2, 1, 1));
    }

    public List<RegistroProductoDTO> GetAll() {
        return registros;
    }

    public RegistroProductoDTO GetByID(int id) {
        return registros.get(id);
    }

    public RegistroProductoDTO Create(RegistroProductoDTO nuevo) {
        registros.add(nuevo);
        return nuevo;
    }

    public List<RegistroProductoDTO> GetByOrdenCompraID(int id) {
        List<RegistroProductoDTO> ret = new ArrayList<>();
        for (RegistroProductoDTO item : registros) {
            if(item.getOrdenCompraID() == id) ret.add(item);
        }
        return ret;
    }
}

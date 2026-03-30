package com.exp1_s2_b.app1b.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrdenCompraResponseDTO {
    private int id;
    private List<RegistroProductoDTO> productos;
    private int total;
}

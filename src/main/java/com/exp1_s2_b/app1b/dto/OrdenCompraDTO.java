package com.exp1_s2_b.app1b.dto;

import java.util.ArrayList;
import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrdenCompraDTO {
    
    @PositiveOrZero(message = "id debe ser igual o mayor que 0")
    private int id;

    @NotBlank(message = "debe ingresar registro de producto(s)")
    private List<RegistroProductoDTO> productos = new ArrayList<>();

    @PositiveOrZero(message = "id debe ser igual o mayor que 0")
    private int total;
}

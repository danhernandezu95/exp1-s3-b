package com.exp1_s2_b.app1b.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductoDTO {

    @PositiveOrZero(message = "id debe ser igual o mayor que 0")
    private int id;

    @NotBlank(message = "debe ingresar nombre producto")
    private String nombre;

    @PositiveOrZero(message = "precio debe ser igual o mayor que 0")
    private int precio;
}

package com.exp1_s2_b.app1b.dto;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegistroProductoDTO {
    
    @PositiveOrZero(message = "id debe ser mayor o igual que 0")
    private int id;

    @PositiveOrZero(message = "orden de compra id debe ser mayor o igual que 0")
    private int ordenCompraID;

    @PositiveOrZero(message = "id producto debe ser mayor o igual que 0")
    private int productoID;

    @Positive(message = "cantidad debe ser mayor que 0")
    private int cantidad;
}

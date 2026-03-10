package com.example.pedidos.commons.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;

@Data
@Builder
@Getter
@Setter
@AllArgsConstructor
public class PedidoDto {

    private String uuid;
    private Double monto_total;
    private String fecha_creacion;
    private Boolean requiere_revison;

    private PedidoDto(){

    }

    @NotNull
    @NotEmpty
    private List<ProductoDto> productos;

}

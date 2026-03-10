package com.example.pedidos.commons.dto;

import jakarta.annotation.Nonnull;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductoDto {

    private String uuid;
    @NotNull
    @NotEmpty
    private String nombre;
    @NotNull
    @NotEmpty
    private Double precio;
}

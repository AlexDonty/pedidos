package com.example.pedidos.entity;

import jakarta.persistence.*;
import lombok.*;

@Table(name="producto")
@Entity
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String uuid;
    private String nombre;
    private Double precio;

}

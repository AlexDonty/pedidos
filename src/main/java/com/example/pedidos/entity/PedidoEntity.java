package com.example.pedidos.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Table(name="pedido")
@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PedidoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String uuid;
    private LocalDate fecha_creacion;
    @OneToMany(fetch = FetchType.EAGER,cascade = CascadeType.PERSIST)
    private List<ProductoEntity> productos;
    private double monto_total;
    private boolean requiere_revison;
}

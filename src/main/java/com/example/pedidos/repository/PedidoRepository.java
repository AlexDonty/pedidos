package com.example.pedidos.repository;

import com.example.pedidos.entity.PedidoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<PedidoEntity, String> {

    PedidoEntity findByUuid(String uuid);
}

package com.example.pedidos.service;

import com.example.pedidos.commons.dto.PedidoDto;
import com.example.pedidos.commons.exception.NotFountExceptio;

public interface PedidosService {

    PedidoDto crearPedido(PedidoDto pedidoDto);

    PedidoDto obtenerPedido(String uuid) throws NotFountExceptio;
}

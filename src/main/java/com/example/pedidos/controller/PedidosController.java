package com.example.pedidos.controller;

import com.example.pedidos.commons.dto.PedidoDto;
import com.example.pedidos.commons.exception.NotFountExceptio;
import com.example.pedidos.service.PedidosService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.function.Predicate;

@RestController
@RequestMapping("/api/v1/pedidos")
@RequiredArgsConstructor
public class PedidosController {

    private final PedidosService pedidosService;

    @PostMapping()
    public ResponseEntity getPedidos(@RequestBody @Validated PedidoDto pedidoDto){
        Predicate<String> predicate = s -> s.length() >5;
        return ResponseEntity.ok(pedidosService.crearPedido(pedidoDto));
    }

    @GetMapping("/{uuid}")
    public ResponseEntity getPedido(@PathVariable String uuid) throws NotFountExceptio {
        return ResponseEntity.ok(pedidosService.obtenerPedido(uuid));
    }
}

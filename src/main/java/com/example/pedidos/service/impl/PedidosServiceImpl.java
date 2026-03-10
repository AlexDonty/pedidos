package com.example.pedidos.service.impl;

import com.example.pedidos.commons.Constans;
import com.example.pedidos.commons.dto.PedidoDto;
import com.example.pedidos.commons.dto.ProductoDto;
import com.example.pedidos.commons.exception.NotFountExceptio;
import com.example.pedidos.entity.PedidoEntity;
import com.example.pedidos.entity.ProductoEntity;
import com.example.pedidos.repository.PedidoRepository;
import com.example.pedidos.service.PedidosService;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidosServiceImpl implements PedidosService {

    private final PedidoRepository pedidoRepository;
    private final ModelMapper modelMapper;

    @Override
    public PedidoDto crearPedido(PedidoDto pedidoDto) {

        double total = pedidoDto.getProductos().stream()
                .mapToDouble(ProductoDto::getPrecio).sum();

        PedidoEntity pedidoEntity =  pedidoRepository.save(PedidoEntity.builder()
                        .fecha_creacion(LocalDate.now())
                        .monto_total(total)
                        .requiere_revison(total > Constans.MONTO)
                        .productos(crearProdcuto(pedidoDto.getProductos()))
                .build());
        return modelMapper.map(pedidoEntity,PedidoDto.class);
    }

    private List<ProductoEntity> crearProdcuto(@NotNull @NotEmpty List<ProductoDto> productos) {
        return productos.stream().map(d -> ProductoEntity.builder()
                .precio(d.getPrecio())
                .nombre(d.getNombre())
                .build()).toList();
    }

    @Override
    public PedidoDto obtenerPedido(String uuid) throws NotFountExceptio {

        final PedidoEntity pedido = pedidoRepository.findByUuid(uuid);
        if (ObjectUtils.isEmpty(pedido)){
            throw new NotFountExceptio("No se encontro el producto");
        }

        return modelMapper.map(pedido,PedidoDto.class);
    }
}

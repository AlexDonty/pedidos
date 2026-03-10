package com.example.pedidos.commons.dto;

import lombok.*;

@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ResponseErrorDto {

    private String message;

    private int code;
}

package com.example.pedidos.configuration;

import com.example.pedidos.commons.dto.ResponseErrorDto;
import com.example.pedidos.commons.exception.NotFountExceptio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ControllerAd {

    @ExceptionHandler(NotFountExceptio.class)
    public ResponseEntity<ResponseErrorDto> badResquestMethod(NotFountExceptio e){
        return new ResponseEntity<>(ResponseErrorDto.builder()
                .message(e.getMessage())
                .build(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseErrorDto> badResquestMethodValidator (MethodArgumentNotValidException e){
        return new ResponseEntity<>(ResponseErrorDto.builder()
                .message(e.getMessage())
                .code(404)
                .build(), HttpStatus.BAD_REQUEST);
    }

}

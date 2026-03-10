package com.example.pedidos.commons.exception;

public class NotFountExceptio extends RuntimeException{

    private int code;
    private String message;

    public NotFountExceptio(String message) {
        super(message);
        this.message = message;
    }
}

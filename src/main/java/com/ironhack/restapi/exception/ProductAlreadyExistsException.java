package com.ironhack.restapi.exception;

public class ProductAlreadyExistsException extends RuntimeException {

    public ProductAlreadyExistsException(String name) {
        super("A product named '" + name + "' already exists");
    }
}

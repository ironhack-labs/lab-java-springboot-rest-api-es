package com.ironhack.restapi.exception;

public class CustomerNotFoundException extends RuntimeException {

    public CustomerNotFoundException(String email) {
        super("Customer not found: " + email);
    }
}

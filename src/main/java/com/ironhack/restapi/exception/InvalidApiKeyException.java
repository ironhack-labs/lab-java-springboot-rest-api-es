package com.ironhack.restapi.exception;

public class InvalidApiKeyException extends RuntimeException {

    public InvalidApiKeyException() {
        super("Invalid API-Key");
    }
}

package com.ironhack.restapi.exception;

import java.math.BigDecimal;

public class InvalidPriceRangeException extends RuntimeException {

    public InvalidPriceRangeException(BigDecimal min, BigDecimal max) {
        super("Invalid price range: min=" + min + ", max=" + max
                + ". Both values must be zero or more, and min cannot be greater than max");
    }
}

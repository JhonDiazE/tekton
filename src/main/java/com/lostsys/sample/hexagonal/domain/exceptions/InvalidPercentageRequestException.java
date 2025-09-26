package com.lostsys.sample.hexagonal.domain.exceptions;

public class InvalidPercentageRequestException extends RuntimeException {
    public InvalidPercentageRequestException(String message) {
        super(message);
    }
}

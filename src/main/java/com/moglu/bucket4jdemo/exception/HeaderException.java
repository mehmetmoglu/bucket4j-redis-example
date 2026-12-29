package com.moglu.bucket4jdemo.exception;

public class HeaderException extends RuntimeException {
    private String header;

    public HeaderException(String header, String message) {
        super(message);
        this.header = header;
    }
}

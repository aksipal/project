package com.example.platform.common.exception;

public class PlatformException extends RuntimeException {
    private final String code;

    public PlatformException(String message, String code) {
        super(message);
        this.code = code;
    }

    public PlatformException(String message, String code, Throwable cause) {
        super(message, cause);
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}


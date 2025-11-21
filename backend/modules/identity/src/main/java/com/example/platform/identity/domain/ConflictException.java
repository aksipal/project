package com.example.platform.identity.domain;

import com.example.platform.common.exception.PlatformException;

public class ConflictException extends PlatformException {
    public ConflictException(String message) {
        super(message, "CONFLICT");
    }
}


package com.joyfe.interGalaxia_api.exception;

// Excepción base del dominio. Es unchecked (hereda de RuntimeException).
public abstract class InterGalaxiaException extends RuntimeException {

    protected InterGalaxiaException(String message) {
        super(message);
    }
}

package com.joyfe.interGalaxia_api.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class PlayerDorsalAlreadyExistsException extends InterGalaxiaException {

    public PlayerDorsalAlreadyExistsException(int dorsal) {
        super("Ya existe un jugador con el dorsal " + dorsal);
    }
}

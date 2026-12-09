package com.joyfe.interGalaxia_api.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class TeamStandingNotFoundException extends InterGalaxiaException {

    private final Long id;

    public TeamStandingNotFoundException(Long id) {
        super("No existe ningún equipo en la clasificación con id " + id);
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}

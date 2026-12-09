package com.joyfe.interGalaxia_api.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class GalleryNotFoundException extends InterGalaxiaException {

    private final Long id;

    public GalleryNotFoundException(Long id) {
        super("No existe ningún elemento de galería con id " + id);
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}

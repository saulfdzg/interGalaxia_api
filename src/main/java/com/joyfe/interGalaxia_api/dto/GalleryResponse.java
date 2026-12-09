package com.joyfe.interGalaxia_api.dto;

import com.joyfe.interGalaxia_api.model.MediaType;

// Representación de un elemento multimedia de la galería.
public record GalleryResponse(
        Long id,
        String title,
        String subtitle,
        String description,
        MediaType type,
        String typeValue,
        String path) {
}

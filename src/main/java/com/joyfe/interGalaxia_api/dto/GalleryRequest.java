package com.joyfe.interGalaxia_api.dto;

import com.joyfe.interGalaxia_api.model.MediaType;

// Cuerpo JSON para añadir una foto o vídeo a la galería (POST /api/galeria).
public record GalleryRequest(
        String title,
        String subtitle,
        String description,
        MediaType type,
        String path) {
}

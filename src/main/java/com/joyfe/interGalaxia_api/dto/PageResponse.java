package com.joyfe.interGalaxia_api.dto;

import java.util.List;

// Respuesta paginada genérica para los listados de la API.
public record PageResponse<T>(
        List<T> content,
        int page,
        int size,
        long totalElements,
        int totalPages,
        boolean first,
        boolean last) {
}

package com.joyfe.interGalaxia_api.service;

import com.joyfe.interGalaxia_api.dto.PageResponse;

import java.util.List;

// Utilidad compartida para paginar cualquier lista en memoria sin duplicar lógica.
final class PaginationHelper {

    private PaginationHelper() {
    }

    static <T> PageResponse<T> paginate(List<T> items, int page, int size) {
        if (page < 0) {
            throw new IllegalArgumentException("El número de página no puede ser negativo: " + page);
        }
        if (size <= 0) {
            throw new IllegalArgumentException("El tamaño de página debe ser mayor que 0: " + size);
        }

        long totalElements = items.size();
        int totalPages = (int) Math.ceil((double) totalElements / size);
        int fromIndex = page * size;
        List<T> content = fromIndex >= items.size()
                ? List.of()
                : items.subList(fromIndex, Math.min(fromIndex + size, items.size()));

        boolean first = page == 0;
        boolean last = totalPages == 0 || page >= totalPages - 1;

        return new PageResponse<>(content, page, size, totalElements, totalPages, first, last);
    }
}

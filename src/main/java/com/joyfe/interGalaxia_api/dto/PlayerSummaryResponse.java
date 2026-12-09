package com.joyfe.interGalaxia_api.dto;

import com.joyfe.interGalaxia_api.model.Position;

// Representación resumida de un jugador para el listado paginado de la plantilla.
public record PlayerSummaryResponse(
        Long id,
        int dorsal,
        String fullName,
        Position position,
        String positionLabel,
        int matches,
        int goals,
        int assists) {
}

package com.joyfe.interGalaxia_api.dto;

import java.util.List;

// Cuerpo JSON para registrar el marcador y goleadores (PATCH /api/partidos/{id}/resultado).
public record MatchResultRequest(
        int homeScore,
        int awayScore,
        List<String> scorers) {
}

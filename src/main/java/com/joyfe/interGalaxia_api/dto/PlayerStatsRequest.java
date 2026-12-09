package com.joyfe.interGalaxia_api.dto;

// Cuerpo JSON para sumar estadísticas tras un partido (PATCH /api/jugadores/{id}/estadisticas).
public record PlayerStatsRequest(
        int goals,
        int assists,
        int yellowCards,
        int redCards) {
}

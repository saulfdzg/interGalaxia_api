package com.joyfe.interGalaxia_api.dto;

// Resumen del club para los KPIs y tarjeta de próximo partido en Home.
public record ClubSummaryResponse(
        String clubName,
        int position,
        int points,
        int goalsFor,
        int goalDifference,
        int wins,
        MatchSummaryResponse nextMatch) {
}

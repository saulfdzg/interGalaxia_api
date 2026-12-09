package com.joyfe.interGalaxia_api.dto;

import java.time.LocalDate;
import java.time.LocalTime;

// Cuerpo JSON para crear un nuevo partido (POST /api/partidos).
public record MatchRequest(
        int round,
        LocalDate date,
        LocalTime time,
        String venue,
        String homeTeam,
        String awayTeam) {
}

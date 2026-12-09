package com.joyfe.interGalaxia_api.dto;

import java.time.LocalDate;
import java.time.LocalTime;

// Representación resumida de un partido para el calendario paginado y próximo partido.
public record MatchSummaryResponse(
        Long id,
        int round,
        LocalDate date,
        LocalTime time,
        String venue,
        String homeTeam,
        String awayTeam,
        boolean played,
        Integer homeScore,
        Integer awayScore) {
}

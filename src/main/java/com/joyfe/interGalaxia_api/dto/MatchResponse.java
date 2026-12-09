package com.joyfe.interGalaxia_api.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

// Representación completa de un partido (detalle para el modal y respuestas).
public record MatchResponse(
        Long id,
        int round,
        LocalDate date,
        LocalTime time,
        String venue,
        String homeTeam,
        String awayTeam,
        boolean played,
        Integer homeScore,
        Integer awayScore,
        List<String> scorers,
        Long mvpPlayerId,
        Map<Long, Integer> mvpVotes) {
}

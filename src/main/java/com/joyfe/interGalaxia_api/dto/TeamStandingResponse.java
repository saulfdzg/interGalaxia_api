package com.joyfe.interGalaxia_api.dto;

import java.util.List;

// Fila de la tabla de clasificación.
public record TeamStandingResponse(
        Long id,
        int position,
        String team,
        int played,
        int won,
        int drawn,
        int lost,
        int goalsFor,
        int goalsAgainst,
        int goalDifference,
        int points,
        List<String> form,
        boolean club) {
}

package com.joyfe.interGalaxia_api.dto;

import java.util.List;

// Rankings de goleadores, asistentes y participación/disciplina.
public record PlayerRankingsResponse(
        List<PlayerResponse> topScorers,
        List<PlayerResponse> topAssists,
        List<PlayerResponse> byMatches) {
}

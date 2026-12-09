package com.joyfe.interGalaxia_api.dto;

// Cuerpo JSON para votar MVP en un partido (POST /api/partidos/{id}/mvp).
public record MvpVoteRequest(Long playerId) {
}

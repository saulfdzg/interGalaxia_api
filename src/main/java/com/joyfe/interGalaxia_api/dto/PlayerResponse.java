package com.joyfe.interGalaxia_api.dto;

import com.joyfe.interGalaxia_api.model.Position;

import java.util.List;

// Representación completa de un jugador (detalle y respuesta tras crear/actualizar).
public record PlayerResponse(
        Long id,
        String firstName,
        String lastName,
        String fullName,
        int dorsal,
        Position position,
        String positionLabel,
        int matches,
        int goals,
        int assists,
        int yellowCards,
        int redCards,
        List<Integer> rating) {
}

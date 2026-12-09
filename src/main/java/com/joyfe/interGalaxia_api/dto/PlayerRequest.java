package com.joyfe.interGalaxia_api.dto;

import com.joyfe.interGalaxia_api.model.Position;

import java.util.List;

// Cuerpo JSON para dar de alta (POST) o modificar (PUT) un jugador.
public record PlayerRequest(
        String firstName,
        String lastName,
        int dorsal,
        Position position,
        List<Integer> rating) {
}

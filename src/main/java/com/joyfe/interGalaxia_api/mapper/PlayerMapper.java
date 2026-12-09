package com.joyfe.interGalaxia_api.mapper;

import com.joyfe.interGalaxia_api.dto.PlayerRequest;
import com.joyfe.interGalaxia_api.dto.PlayerResponse;
import com.joyfe.interGalaxia_api.dto.PlayerSummaryResponse;
import com.joyfe.interGalaxia_api.model.Player;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PlayerMapper {

    public Player toEntity(Long id, PlayerRequest request) {
        List<Integer> rating = request.rating() != null ? request.rating() : List.of(50, 50, 50, 50, 50);
        return new Player(
                id,
                request.firstName(),
                request.lastName(),
                request.dorsal(),
                request.position(),
                0,
                0,
                0,
                0,
                0,
                rating);
    }

    public PlayerResponse toResponse(Player player) {
        return new PlayerResponse(
                player.getId(),
                player.getFirstName(),
                player.getLastName(),
                player.getFullName(),
                player.getDorsal(),
                player.getPosition(),
                player.getPosition().getLabel(),
                player.getMatches(),
                player.getGoals(),
                player.getAssists(),
                player.getYellowCards(),
                player.getRedCards(),
                player.getRating());
    }

    public PlayerSummaryResponse toSummary(Player player) {
        return new PlayerSummaryResponse(
                player.getId(),
                player.getDorsal(),
                player.getFullName(),
                player.getPosition(),
                player.getPosition().getLabel(),
                player.getMatches(),
                player.getGoals(),
                player.getAssists());
    }
}

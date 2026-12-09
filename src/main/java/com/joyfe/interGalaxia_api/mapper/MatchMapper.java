package com.joyfe.interGalaxia_api.mapper;

import com.joyfe.interGalaxia_api.dto.MatchRequest;
import com.joyfe.interGalaxia_api.dto.MatchResponse;
import com.joyfe.interGalaxia_api.dto.MatchSummaryResponse;
import com.joyfe.interGalaxia_api.model.Match;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MatchMapper {

    public Match toEntity(Long id, MatchRequest request) {
        return new Match(
                id,
                request.round(),
                request.date(),
                request.time(),
                request.venue(),
                request.homeTeam(),
                request.awayTeam(),
                false,
                null,
                null,
                List.of());
    }

    public MatchResponse toResponse(Match match) {
        return new MatchResponse(
                match.getId(),
                match.getRound(),
                match.getDate(),
                match.getTime(),
                match.getVenue(),
                match.getHomeTeam(),
                match.getAwayTeam(),
                match.isPlayed(),
                match.getHomeScore(),
                match.getAwayScore(),
                match.getScorers(),
                match.getMvpPlayerId(),
                match.getMvpVotes());
    }

    public MatchSummaryResponse toSummary(Match match) {
        return new MatchSummaryResponse(
                match.getId(),
                match.getRound(),
                match.getDate(),
                match.getTime(),
                match.getVenue(),
                match.getHomeTeam(),
                match.getAwayTeam(),
                match.isPlayed(),
                match.getHomeScore(),
                match.getAwayScore());
    }
}

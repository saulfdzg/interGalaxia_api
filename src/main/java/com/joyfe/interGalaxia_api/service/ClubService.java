package com.joyfe.interGalaxia_api.service;

import com.joyfe.interGalaxia_api.dto.ClubSummaryResponse;
import com.joyfe.interGalaxia_api.dto.MatchSummaryResponse;
import com.joyfe.interGalaxia_api.model.TeamStanding;
import org.springframework.stereotype.Service;

@Service
public class ClubService {

    private final StandingService standingService;
    private final MatchService matchService;

    public ClubService(StandingService standingService, MatchService matchService) {
        this.standingService = standingService;
        this.matchService = matchService;
    }

    public ClubSummaryResponse getSummary() {
        TeamStanding club = standingService.getClubStanding();
        MatchSummaryResponse nextMatch = matchService.findNextClubMatch();

        return new ClubSummaryResponse(
                club.getTeam(),
                club.getPosition(),
                club.getPoints(),
                club.getGoalsFor(),
                club.getGoalDifference(),
                club.getWon(),
                nextMatch);
    }
}

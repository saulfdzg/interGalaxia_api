package com.joyfe.interGalaxia_api.mapper;

import com.joyfe.interGalaxia_api.dto.TeamStandingResponse;
import com.joyfe.interGalaxia_api.model.TeamStanding;
import org.springframework.stereotype.Component;

@Component
public class TeamStandingMapper {

    public TeamStandingResponse toResponse(TeamStanding standing) {
        return new TeamStandingResponse(
                standing.getId(),
                standing.getPosition(),
                standing.getTeam(),
                standing.getPlayed(),
                standing.getWon(),
                standing.getDrawn(),
                standing.getLost(),
                standing.getGoalsFor(),
                standing.getGoalsAgainst(),
                standing.getGoalDifference(),
                standing.getPoints(),
                standing.getForm(),
                standing.isClub());
    }
}

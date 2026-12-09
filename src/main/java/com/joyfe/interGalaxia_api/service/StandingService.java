package com.joyfe.interGalaxia_api.service;

import com.joyfe.interGalaxia_api.dto.TeamStandingResponse;
import com.joyfe.interGalaxia_api.exception.TeamStandingNotFoundException;
import com.joyfe.interGalaxia_api.mapper.TeamStandingMapper;
import com.joyfe.interGalaxia_api.model.TeamStanding;
import com.joyfe.interGalaxia_api.repository.TeamStandingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StandingService {

    private final TeamStandingRepository standingRepository;
    private final TeamStandingMapper standingMapper;

    public StandingService(TeamStandingRepository standingRepository, TeamStandingMapper standingMapper) {
        this.standingRepository = standingRepository;
        this.standingMapper = standingMapper;
    }

    public List<TeamStandingResponse> findAll(String search) {
        return standingRepository.findByTeamContaining(search).stream()
                .map(standingMapper::toResponse)
                .toList();
    }

    public TeamStanding getClubStanding() {
        return standingRepository.findClub()
                .orElseThrow(() -> new TeamStandingNotFoundException(0L));
    }
}

package com.joyfe.interGalaxia_api.repository;

import com.joyfe.interGalaxia_api.model.TeamStanding;

import java.util.List;
import java.util.Optional;

public interface TeamStandingRepository extends Repository<TeamStanding, Long> {

    List<TeamStanding> findByTeamContaining(String search);

    Optional<TeamStanding> findClub();
}

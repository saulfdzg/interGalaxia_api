package com.joyfe.interGalaxia_api.repository;

import com.joyfe.interGalaxia_api.model.Match;

import java.util.List;

public interface MatchRepository extends Repository<Match, Long> {

    List<Match> findByRound(int round);

    List<Match> findByPlayed(boolean played);

    Long nextId();
}

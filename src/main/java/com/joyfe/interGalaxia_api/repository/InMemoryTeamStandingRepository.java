package com.joyfe.interGalaxia_api.repository;

import com.joyfe.interGalaxia_api.model.TeamStanding;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryTeamStandingRepository implements TeamStandingRepository {

    private final Map<Long, TeamStanding> standings = new ConcurrentHashMap<>();

    @Override
    public TeamStanding save(TeamStanding standing) {
        standings.put(standing.getId(), standing);
        return standing;
    }

    @Override
    public Optional<TeamStanding> findById(Long id) {
        return Optional.ofNullable(standings.get(id));
    }

    @Override
    public List<TeamStanding> findAll() {
        return standings.values().stream()
                .sorted(Comparator.comparingInt(TeamStanding::getPosition))
                .toList();
    }

    @Override
    public boolean deleteById(Long id) {
        return standings.remove(id) != null;
    }

    @Override
    public int count() {
        return standings.size();
    }

    @Override
    public List<TeamStanding> findByTeamContaining(String search) {
        if (search == null || search.isBlank()) {
            return findAll();
        }
        String term = search.strip().toLowerCase(Locale.ROOT);
        return findAll().stream()
                .filter(standing -> standing.getTeam().toLowerCase(Locale.ROOT).contains(term))
                .toList();
    }

    @Override
    public Optional<TeamStanding> findClub() {
        return standings.values().stream()
                .filter(TeamStanding::isClub)
                .findFirst();
    }
}

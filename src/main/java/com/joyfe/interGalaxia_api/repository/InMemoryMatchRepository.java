package com.joyfe.interGalaxia_api.repository;

import com.joyfe.interGalaxia_api.model.Match;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryMatchRepository implements MatchRepository {

    private final Map<Long, Match> matches = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    @Override
    public Match save(Match match) {
        matches.put(match.getId(), match);
        sequence.accumulateAndGet(match.getId(), Math::max);
        return match;
    }

    @Override
    public Optional<Match> findById(Long id) {
        return Optional.ofNullable(matches.get(id));
    }

    @Override
    public List<Match> findAll() {
        return matches.values().stream()
                .sorted(Comparator.comparingInt(Match::getRound)
                        .thenComparing(Match::getDate)
                        .thenComparing(Match::getTime))
                .toList();
    }

    @Override
    public boolean deleteById(Long id) {
        return matches.remove(id) != null;
    }

    @Override
    public int count() {
        return matches.size();
    }

    @Override
    public List<Match> findByRound(int round) {
        return findAll().stream()
                .filter(match -> match.getRound() == round)
                .toList();
    }

    @Override
    public List<Match> findByPlayed(boolean played) {
        return findAll().stream()
                .filter(match -> match.isPlayed() == played)
                .toList();
    }

    @Override
    public Long nextId() {
        return sequence.incrementAndGet();
    }
}

package com.joyfe.interGalaxia_api.repository;

import com.joyfe.interGalaxia_api.model.Player;
import com.joyfe.interGalaxia_api.model.Position;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryPlayerRepository implements PlayerRepository {

    private final Map<Long, Player> players = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    @Override
    public Player save(Player player) {
        players.put(player.getId(), player);
        sequence.accumulateAndGet(player.getId(), Math::max);
        return player;
    }

    @Override
    public Optional<Player> findById(Long id) {
        return Optional.ofNullable(players.get(id));
    }

    @Override
    public List<Player> findAll() {
        return players.values().stream()
                .sorted(Comparator.comparingLong(Player::getId))
                .toList();
    }

    @Override
    public boolean deleteById(Long id) {
        return players.remove(id) != null;
    }

    @Override
    public int count() {
        return players.size();
    }

    @Override
    public List<Player> findByPosition(Position position) {
        return findAll().stream()
                .filter(player -> player.getPosition() == position)
                .toList();
    }

    @Override
    public Optional<Player> findByDorsal(int dorsal) {
        return players.values().stream()
                .filter(player -> player.getDorsal() == dorsal)
                .findFirst();
    }

    @Override
    public Long nextId() {
        return sequence.incrementAndGet();
    }
}

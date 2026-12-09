package com.joyfe.interGalaxia_api.repository;

import com.joyfe.interGalaxia_api.model.Player;
import com.joyfe.interGalaxia_api.model.Position;

import java.util.List;
import java.util.Optional;

public interface PlayerRepository extends Repository<Player, Long> {

    List<Player> findByPosition(Position position);

    Optional<Player> findByDorsal(int dorsal);

    Long nextId();
}

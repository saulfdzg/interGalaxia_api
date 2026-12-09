package com.joyfe.interGalaxia_api.service;

import com.joyfe.interGalaxia_api.dto.PageResponse;
import com.joyfe.interGalaxia_api.dto.PlayerRankingsResponse;
import com.joyfe.interGalaxia_api.dto.PlayerRequest;
import com.joyfe.interGalaxia_api.dto.PlayerResponse;
import com.joyfe.interGalaxia_api.dto.PlayerStatsRequest;
import com.joyfe.interGalaxia_api.dto.PlayerSummaryResponse;
import com.joyfe.interGalaxia_api.exception.PlayerDorsalAlreadyExistsException;
import com.joyfe.interGalaxia_api.exception.PlayerNotFoundException;
import com.joyfe.interGalaxia_api.mapper.PlayerMapper;
import com.joyfe.interGalaxia_api.model.Player;
import com.joyfe.interGalaxia_api.model.Position;
import com.joyfe.interGalaxia_api.repository.PlayerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class PlayerService {

    private static final Logger log = LoggerFactory.getLogger(PlayerService.class);

    private final PlayerRepository playerRepository;
    private final PlayerMapper playerMapper;

    public PlayerService(PlayerRepository playerRepository, PlayerMapper playerMapper) {
        this.playerRepository = playerRepository;
        this.playerMapper = playerMapper;
    }

    public PageResponse<PlayerSummaryResponse> findAll(Position position, int page, int size) {
        List<Player> players = position == null
                ? playerRepository.findAll()
                : playerRepository.findByPosition(position);

        List<PlayerSummaryResponse> summaries = players.stream()
                .map(playerMapper::toSummary)
                .toList();

        return PaginationHelper.paginate(summaries, page, size);
    }

    public PlayerResponse findById(Long id) {
        return playerMapper.toResponse(getPlayer(id));
    }

    public PlayerRankingsResponse getRankings() {
        List<Player> all = playerRepository.findAll();

        List<PlayerResponse> topScorers = all.stream()
                .filter(player -> player.getGoals() > 0)
                .sorted(Comparator.comparingInt(Player::getGoals)
                        .thenComparingInt(Player::getAssists)
                        .reversed())
                .limit(5)
                .map(playerMapper::toResponse)
                .toList();

        List<PlayerResponse> topAssists = all.stream()
                .filter(player -> player.getAssists() > 0)
                .sorted(Comparator.comparingInt(Player::getAssists)
                        .thenComparingInt(Player::getGoals)
                        .reversed())
                .limit(5)
                .map(playerMapper::toResponse)
                .toList();

        List<PlayerResponse> byMatches = all.stream()
                .sorted(Comparator.comparingInt(Player::getMatches).reversed()
                        .thenComparingInt(Player::getYellowCards))
                .limit(5)
                .map(playerMapper::toResponse)
                .toList();

        return new PlayerRankingsResponse(topScorers, topAssists, byMatches);
    }

    public PlayerResponse create(PlayerRequest request) {
        playerRepository.findByDorsal(request.dorsal()).ifPresent(existing -> {
            throw new PlayerDorsalAlreadyExistsException(request.dorsal());
        });

        Player player = playerMapper.toEntity(playerRepository.nextId(), request);
        Player saved = playerRepository.save(player);
        log.info("Alta de jugador: {}", saved);
        return playerMapper.toResponse(saved);
    }

    public PlayerResponse update(Long id, PlayerRequest request) {
        Player player = getPlayer(id);

        playerRepository.findByDorsal(request.dorsal())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new PlayerDorsalAlreadyExistsException(request.dorsal());
                });

        List<Integer> rating = request.rating() != null ? request.rating() : player.getRating();
        player.updateDetails(request.firstName(), request.lastName(), request.dorsal(), request.position(), rating);
        Player saved = playerRepository.save(player);
        log.info("Actualización de jugador: {}", saved);
        return playerMapper.toResponse(saved);
    }

    public PlayerResponse addMatchStats(Long id, PlayerStatsRequest request) {
        Player player = getPlayer(id);
        player.addMatchStats(request.goals(), request.assists(), request.yellowCards(), request.redCards());
        Player saved = playerRepository.save(player);
        log.info("Estadísticas actualizadas para jugador {}: +{}G +{}A", id, request.goals(), request.assists());
        return playerMapper.toResponse(saved);
    }

    public void delete(Long id) {
        if (!playerRepository.deleteById(id)) {
            throw new PlayerNotFoundException(id);
        }
        log.info("Baja de jugador: {}", id);
    }

    private Player getPlayer(Long id) {
        return playerRepository.findById(id)
                .orElseThrow(() -> new PlayerNotFoundException(id));
    }
}

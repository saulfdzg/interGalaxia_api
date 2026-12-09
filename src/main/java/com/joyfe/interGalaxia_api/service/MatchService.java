package com.joyfe.interGalaxia_api.service;

import com.joyfe.interGalaxia_api.dto.MatchRequest;
import com.joyfe.interGalaxia_api.dto.MatchResponse;
import com.joyfe.interGalaxia_api.dto.MatchResultRequest;
import com.joyfe.interGalaxia_api.dto.MatchSummaryResponse;
import com.joyfe.interGalaxia_api.dto.MvpVoteRequest;
import com.joyfe.interGalaxia_api.dto.PageResponse;
import com.joyfe.interGalaxia_api.exception.MatchNotFoundException;
import com.joyfe.interGalaxia_api.exception.PlayerNotFoundException;
import com.joyfe.interGalaxia_api.mapper.MatchMapper;
import com.joyfe.interGalaxia_api.model.Match;
import com.joyfe.interGalaxia_api.repository.MatchRepository;
import com.joyfe.interGalaxia_api.repository.PlayerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
public class MatchService {

    private static final Logger log = LoggerFactory.getLogger(MatchService.class);
    public static final String CLUB_NAME = "Inter Galaxia FS";

    private final MatchRepository matchRepository;
    private final PlayerRepository playerRepository;
    private final MatchMapper matchMapper;

    public MatchService(
            MatchRepository matchRepository,
            PlayerRepository playerRepository,
            MatchMapper matchMapper) {
        this.matchRepository = matchRepository;
        this.playerRepository = playerRepository;
        this.matchMapper = matchMapper;
    }

    public PageResponse<MatchSummaryResponse> findAll(
            Integer round,
            String status,
            boolean onlyClub,
            int page,
            int size) {
        List<MatchSummaryResponse> filtered = matchRepository.findAll().stream()
                .filter(match -> round == null || match.getRound() == round)
                .filter(match -> matchesStatus(match, status))
                .filter(match -> !onlyClub || match.involvesClub(CLUB_NAME))
                .map(matchMapper::toSummary)
                .toList();

        return PaginationHelper.paginate(filtered, page, size);
    }

    public MatchResponse findById(Long id) {
        return matchMapper.toResponse(getMatch(id));
    }

    public MatchResponse create(MatchRequest request) {
        Match match = matchMapper.toEntity(matchRepository.nextId(), request);
        Match saved = matchRepository.save(match);
        log.info("Nuevo partido creado: {}", saved);
        return matchMapper.toResponse(saved);
    }

    public MatchResponse recordResult(Long id, MatchResultRequest request) {
        Match match = getMatch(id);
        match.recordResult(request.homeScore(), request.awayScore(), request.scorers());
        Match saved = matchRepository.save(match);
        log.info("Resultado registrado para partido {}: {}-{}", id, request.homeScore(), request.awayScore());
        return matchMapper.toResponse(saved);
    }

    public MatchResponse voteMvp(Long id, MvpVoteRequest request) {
        Match match = getMatch(id);
        if (request.playerId() == null || playerRepository.findById(request.playerId()).isEmpty()) {
            throw new PlayerNotFoundException(request.playerId());
        }
        match.voteMvp(request.playerId());
        Match saved = matchRepository.save(match);
        log.info("Voto MVP en partido {} para jugador {}", id, request.playerId());
        return matchMapper.toResponse(saved);
    }

    public MatchSummaryResponse findNextClubMatch() {
        LocalDateTime now = LocalDateTime.now();
        Comparator<Match> byDateTime = Comparator.comparing(Match::getDate).thenComparing(Match::getTime);

        List<Match> unplayedClubMatches = matchRepository.findByPlayed(false).stream()
                .filter(match -> match.involvesClub(CLUB_NAME))
                .sorted(byDateTime)
                .toList();

        return unplayedClubMatches.stream()
                .filter(match -> !LocalDateTime.of(match.getDate(), match.getTime()).isBefore(now))
                .findFirst()
                .or(() -> unplayedClubMatches.stream().findFirst())
                .map(matchMapper::toSummary)
                .orElse(null);
    }

    private boolean matchesStatus(Match match, String status) {
        if (status == null || status.isBlank() || status.equalsIgnoreCase("all")) {
            return true;
        }
        if (status.equalsIgnoreCase("played")) {
            return match.isPlayed();
        }
        if (status.equalsIgnoreCase("upcoming")) {
            return !match.isPlayed();
        }
        return true;
    }

    private Match getMatch(Long id) {
        return matchRepository.findById(id)
                .orElseThrow(() -> new MatchNotFoundException(id));
    }
}

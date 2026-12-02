package com.joyfe.interGalaxia_api.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Match {

    private final Long id;
    private final int round;
    private final LocalDate date;
    private final LocalTime time;
    private final String venue;
    private final String homeTeam;
    private final String awayTeam;
    private boolean played;
    private Integer homeScore;
    private Integer awayScore;
    private List<String> scorers;
    private final Map<Long, Integer> mvpVotes;

    public Match(
            Long id,
            int round,
            LocalDate date,
            LocalTime time,
            String venue,
            String homeTeam,
            String awayTeam,
            boolean played,
            Integer homeScore,
            Integer awayScore,
            List<String> scorers) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("El id del partido debe ser positivo: " + id);
        }
        if (round <= 0) {
            throw new IllegalArgumentException("La jornada debe ser mayor que 0: " + round);
        }
        if (date == null) {
            throw new IllegalArgumentException("La fecha del partido es obligatoria");
        }
        if (time == null) {
            throw new IllegalArgumentException("La hora del partido es obligatoria");
        }
        validateText(venue, "El pabellón");
        validateText(homeTeam, "El equipo local");
        validateText(awayTeam, "El equipo visitante");
        if (homeTeam.strip().equalsIgnoreCase(awayTeam.strip())) {
            throw new IllegalArgumentException("El equipo local y visitante no pueden ser el mismo");
        }

        if (played) {
            validateScore(homeScore, "Los goles locales");
            validateScore(awayScore, "Los goles visitantes");
        }

        this.id = id;
        this.round = round;
        this.date = date;
        this.time = time;
        this.venue = venue.strip();
        this.homeTeam = homeTeam.strip();
        this.awayTeam = awayTeam.strip();
        this.played = played;
        this.homeScore = played ? homeScore : null;
        this.awayScore = played ? awayScore : null;
        this.scorers = scorers != null ? List.copyOf(scorers) : List.of();
        this.mvpVotes = new HashMap<>();
    }
// static modificador que hace que el miembro pertenezca a una clase sin necesidad de crear el objeto
    private static void validateText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " no puede estar vacío");
        }
    }

    private static void validateScore(Integer score, String fieldName) {
        if (score == null || score < 0) {
            throw new IllegalArgumentException(fieldName + " deben ser un número mayor o igual a 0");
        }
    }

    public Long getId() {
        return id;
    }

    public int getRound() {
        return round;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }

    public String getVenue() {
        return venue;
    }

    public String getHomeTeam() {
        return homeTeam;
    }

    public String getAwayTeam() {
        return awayTeam;
    }

    public boolean isPlayed() {
        return played;
    }

    public Integer getHomeScore() {
        return homeScore;
    }

    public Integer getAwayScore() {
        return awayScore;
    }

    public List<String> getScorers() {
        return scorers;
    }

    public Map<Long, Integer> getMvpVotes() {
        return Collections.unmodifiableMap(mvpVotes);
    }

    public Long getMvpPlayerId() {
        return mvpVotes.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    public boolean involvesClub(String clubName) {
        if (clubName == null || clubName.isBlank()) {
            return false;
        }
        return homeTeam.equalsIgnoreCase(clubName) || awayTeam.equalsIgnoreCase(clubName);
    }

    public void recordResult(int homeScore, int awayScore, List<String> scorers) {
        validateScore(homeScore, "Los goles locales");
        validateScore(awayScore, "Los goles visitantes");

        this.played = true;
        this.homeScore = homeScore;
        this.awayScore = awayScore;
        this.scorers = scorers != null ? List.copyOf(scorers) : List.of();
    }

    public void voteMvp(Long playerId) {
        if (!played) {
            throw new IllegalStateException("No se puede votar MVP en un partido que aún no se ha jugado");
        }
        if (playerId == null || playerId <= 0) {
            throw new IllegalArgumentException("El id del jugador debe ser positivo: " + playerId);
        }
        mvpVotes.merge(playerId, 1, Integer::sum);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Match other)) {
            return false;
        }
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Match[id=" + id + ", round=" + round + ", " + homeTeam + " vs " + awayTeam + ", played=" + played + "]";
    }
}

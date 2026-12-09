package com.joyfe.interGalaxia_api.model;

import java.util.List;
import java.util.Objects;

public class TeamStanding {

    private final Long id;
    private int position;
    private final String team;
    private int played;
    private int won;
    private int drawn;
    private int lost;
    private int goalsFor;
    private int goalsAgainst;
    private int points;
    private List<String> form; // ["V", "E", "D"]
    private final boolean club;

    public TeamStanding(
            Long id,
            int position,
            String team,
            int played,
            int won,
            int drawn,
            int lost,
            int goalsFor,
            int goalsAgainst,
            int points,
            List<String> form,
            boolean club) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("El id del equipo debe ser positivo: " + id);
        }
        if (position <= 0) {
            throw new IllegalArgumentException("La posición debe ser mayor que 0: " + position);
        }
        if (team == null || team.isBlank()) {
            throw new IllegalArgumentException("El nombre del equipo no puede estar vacío");
        }
        validateNonNegative(played, "Partidos jugados");
        validateNonNegative(won, "Partidos ganados");
        validateNonNegative(drawn, "Partidos empatados");
        validateNonNegative(lost, "Partidos perdidos");
        validateNonNegative(goalsFor, "Goles a favor");
        validateNonNegative(goalsAgainst, "Goles en contra");
        validateNonNegative(points, "Puntos");

        this.id = id;
        this.position = position;
        this.team = team.strip();
        this.played = played;
        this.won = won;
        this.drawn = drawn;
        this.lost = lost;
        this.goalsFor = goalsFor;
        this.goalsAgainst = goalsAgainst;
        this.points = points;
        this.form = form != null ? List.copyOf(form) : List.of();
        this.club = club;
    }

    private static void validateNonNegative(int value, String fieldName) {
        if (value < 0) {
            throw new IllegalArgumentException(fieldName + " no puede ser negativo: " + value);
        }
    }

    public Long getId() {
        return id;
    }

    public int getPosition() {
        return position;
    }

    public String getTeam() {
        return team;
    }

    public int getPlayed() {
        return played;
    }

    public int getWon() {
        return won;
    }

    public int getDrawn() {
        return drawn;
    }

    public int getLost() {
        return lost;
    }

    public int getGoalsFor() {
        return goalsFor;
    }

    public int getGoalsAgainst() {
        return goalsAgainst;
    }

    public int getGoalDifference() {
        return goalsFor - goalsAgainst;
    }

    public int getPoints() {
        return points;
    }

    public List<String> getForm() {
        return form;
    }

    public boolean isClub() {
        return club;
    }

    public void updatePosition(int position) {
        if (position <= 0) {
            throw new IllegalArgumentException("La posición debe ser mayor que 0: " + position);
        }
        this.position = position;
    }

    public void updateStats(
            int position,
            int played,
            int won,
            int drawn,
            int lost,
            int goalsFor,
            int goalsAgainst,
            int points,
            List<String> form) {
        if (position <= 0) {
            throw new IllegalArgumentException("La posición debe ser mayor que 0: " + position);
        }
        validateNonNegative(played, "Partidos jugados");
        validateNonNegative(won, "Partidos ganados");
        validateNonNegative(drawn, "Partidos empatados");
        validateNonNegative(lost, "Partidos perdidos");
        validateNonNegative(goalsFor, "Goles a favor");
        validateNonNegative(goalsAgainst, "Goles en contra");
        validateNonNegative(points, "Puntos");

        this.position = position;
        this.played = played;
        this.won = won;
        this.drawn = drawn;
        this.lost = lost;
        this.goalsFor = goalsFor;
        this.goalsAgainst = goalsAgainst;
        this.points = points;
        this.form = form != null ? List.copyOf(form) : List.of();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TeamStanding other)) {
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
        return "TeamStanding[pos=" + position + ", team=" + team + ", pts=" + points + "]";
    }
}

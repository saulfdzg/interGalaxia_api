package com.joyfe.interGalaxia_api.model;

import java.util.List;
import java.util.Objects;

public class Player {

    private final Long id;
    private String firstName;
    private String lastName;
    private int dorsal;
    private Position position;
    private int matches;
    private int goals;
    private int assists;
    private int yellowCards;
    private int redCards;
    private List<Integer> rating; // [Goles, Asistencias, Defensa, Tiros, Minutos] (0-100)

    public Player(
            Long id,
            String firstName,
            String lastName,
            int dorsal,
            Position position,
            int matches,
            int goals,
            int assists,
            int yellowCards,
            int redCards,
            List<Integer> rating) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("El id del jugador debe ser positivo: " + id);
        }
        validateText(firstName, "El nombre");
        validateText(lastName, "El apellido");
        validateNonNegative(dorsal, "El dorsal");
        if (position == null) {
            throw new IllegalArgumentException("La posición es obligatoria");
        }
        validateNonNegative(matches, "Los partidos jugados");
        validateNonNegative(goals, "Los goles");
        validateNonNegative(assists, "Las asistencias");
        validateNonNegative(yellowCards, "Las tarjetas amarillas");
        validateNonNegative(redCards, "Las tarjetas rojas");
        validateRating(rating);

        this.id = id;
        this.firstName = firstName.strip();
        this.lastName = lastName.strip();
        this.dorsal = dorsal;
        this.position = position;
        this.matches = matches;
        this.goals = goals;
        this.assists = assists;
        this.yellowCards = yellowCards;
        this.redCards = redCards;
        this.rating = List.copyOf(rating);
    }

    private static void validateText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " no puede estar vacío");
        }
    }

    private static void validateNonNegative(int value, String fieldName) {
        if (value < 0) {
            throw new IllegalArgumentException(fieldName + " no puede ser negativo: " + value);
        }
    }

    private static void validateRating(List<Integer> rating) {
        if (rating == null || rating.size() != 5) {
            throw new IllegalArgumentException("La valoración debe tener exactamente 5 métricas");
        }
        for (Integer score : rating) {
            if (score == null || score < 0 || score > 100) {
                throw new IllegalArgumentException("Cada métrica de valoración debe estar entre 0 y 100");
            }
        }
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public int getDorsal() {
        return dorsal;
    }

    public Position getPosition() {
        return position;
    }

    public int getMatches() {
        return matches;
    }

    public int getGoals() {
        return goals;
    }

    public int getAssists() {
        return assists;
    }

    public int getYellowCards() {
        return yellowCards;
    }

    public int getRedCards() {
        return redCards;
    }

    public List<Integer> getRating() {
        return rating;
    }

    public void updateDetails(String firstName, String lastName, int dorsal, Position position, List<Integer> rating) {
        validateText(firstName, "El nombre");
        validateText(lastName, "El apellido");
        validateNonNegative(dorsal, "El dorsal");
        if (position == null) {
            throw new IllegalArgumentException("La posición es obligatoria");
        }
        validateRating(rating);

        this.firstName = firstName.strip();
        this.lastName = lastName.strip();
        this.dorsal = dorsal;
        this.position = position;
        this.rating = List.copyOf(rating);
    }

    public void addMatchStats(int goalsScored, int assistsMade, int yellowCardsReceived, int redCardsReceived) {
        validateNonNegative(goalsScored, "Los goles");
        validateNonNegative(assistsMade, "Las asistencias");
        validateNonNegative(yellowCardsReceived, "Las tarjetas amarillas");
        validateNonNegative(redCardsReceived, "Las tarjetas rojas");

        this.matches++;
        this.goals += goalsScored;
        this.assists += assistsMade;
        this.yellowCards += yellowCardsReceived;
        this.redCards += redCardsReceived;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Player other)) {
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
        return "Player[id=" + id + ", dorsal=" + dorsal + ", name=" + getFullName() + ", position=" + position + "]";
    }
    


}

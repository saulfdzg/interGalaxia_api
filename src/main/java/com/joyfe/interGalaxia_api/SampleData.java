package com.joyfe.interGalaxia_api;

import com.joyfe.interGalaxia_api.model.Gallery;
import com.joyfe.interGalaxia_api.model.Match;
import com.joyfe.interGalaxia_api.model.MediaType;
import com.joyfe.interGalaxia_api.model.Player;
import com.joyfe.interGalaxia_api.model.Position;
import com.joyfe.interGalaxia_api.model.TeamStanding;
import com.joyfe.interGalaxia_api.repository.GalleryRepository;
import com.joyfe.interGalaxia_api.repository.MatchRepository;
import com.joyfe.interGalaxia_api.repository.PlayerRepository;
import com.joyfe.interGalaxia_api.repository.TeamStandingRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

// Datos iniciales del club Inter Galaxia FS sincronizados con el frontend.
public final class SampleData {

    private SampleData() {
    }

    public static void load(
            PlayerRepository players,
            MatchRepository matches,
            TeamStandingRepository standings,
            GalleryRepository gallery) {
        loadPlayers(players);
        loadMatches(matches);
        loadStandings(standings);
        loadGallery(gallery);
    }

    private static void loadPlayers(PlayerRepository players) {
        players.save(new Player(1L, "Alejandro", "Vega", 27, Position.PORTERO, 5, 0, 0, 0, 0, List.of(10, 35, 92, 30, 90)));
        players.save(new Player(2L, "Rubén", "Sánchez", 11, Position.CIERRE, 1, 0, 0, 0, 0, List.of(55, 80, 88, 80, 85)));
        players.save(new Player(3L, "David", "Sánchez", 10, Position.ALA, 4, 4, 2, 1, 0, List.of(75, 78, 68, 86, 82)));
        players.save(new Player(4L, "Álvaro", "García", 20, Position.ALA, 5, 4, 5, 1, 0, List.of(78, 94, 72, 88, 88)));
        players.save(new Player(5L, "Martín", "Gordon", 7, Position.PIVOT, 5, 8, 7, 0, 0, List.of(88, 75, 67, 92, 76)));
        players.save(new Player(6L, "Héctor", "Gutiérrez", 29, Position.ALA, 5, 4, 3, 0, 0, List.of(67, 86, 65, 77, 90)));
        players.save(new Player(7L, "Saúl", "Fernández", 14, Position.ALA, 5, 8, 4, 0, 0, List.of(90, 72, 86, 89, 74)));
        players.save(new Player(8L, "Iván", "Ódena", 93, Position.CIERRE, 4, 2, 1, 0, 0, List.of(40, 48, 86, 78, 65)));
        players.save(new Player(9L, "Diego", "Monsalve", 0, Position.CIERRE, 1, 0, 0, 0, 0, List.of(40, 28, 88, 78, 65)));
        players.save(new Player(10L, "Álvaro", "López", 8, Position.PIVOT, 0, 0, 0, 0, 0, List.of(40, 48, 46, 48, 0)));
    }

    private static void loadMatches(MatchRepository matches) {
        // Jornada 1 (Jugada)
        matches.save(new Match(1L, 1, LocalDate.of(2026, 11, 1), LocalTime.of(10, 0), "Pol.Municipal Concepción",
                "Inter Galaxia FS", "Nueva Orleans", true, 11, 1,
                List.of("David Sánchez (3)","Martín Gordon (3)", "Saúl Fernández (2)",  "Álvaro García (2)", "Héctor Gutiérrez (1)")));
        matches.save(new Match(2L, 1, LocalDate.of(2027, 2, 14), LocalTime.of(12, 0), "Pol.Municipal Concepción",
                "CDE Amet", "Salken FC", false, null, null, List.of()));
        matches.save(new Match(3L, 1, LocalDate.of(2026, 10, 18), LocalTime.of(12, 0), "Pol.Municipal Concepción",
                "Cultural Mayonesa", "Rayo patio FC", true, 8, 1, List.of()));
        matches.save(new Match(4L, 1, LocalDate.of(2026, 10, 18), LocalTime.of(13, 0), "Pol.Municipal Concepción",
                "Exploracione", "Ratata CF", true, 1, 2, List.of()));
        matches.save(new Match(5L, 1, LocalDate.of(2026, 10, 18), LocalTime.of(14, 0), "Pol.Municipal Concepción",
                "Futbol Champagne", "Racing San Blas", true, 2, 2, List.of()));

        // Jornada 2 (Jugada)
        matches.save(new Match(6L, 2, LocalDate.of(2026, 10, 25), LocalTime.of(10, 0), "Pol.Municipal Concepción",
                "AOR Distrito XV", "CDE Amet", true, 8, 2, List.of()));
        matches.save(new Match(7L, 2, LocalDate.of(2026, 10, 25), LocalTime.of(11, 0), "Pol.Municipal Concepción",
                "Racing San Blas", "Inter Galaxia FS", true, 1, 2,
                List.of("Martín Gordon (2)")));
        matches.save(new Match(8L, 2, LocalDate.of(2026, 10, 25), LocalTime.of(12, 0), "Pol.Municipal Concepción",
                "Ratata CF", "Futbol Champagne", true, 1, 6, List.of()));
        matches.save(new Match(9L, 2, LocalDate.of(2026, 10, 25), LocalTime.of(13, 0), "Pol.Municipal Concepción",
                "Rayo patio FC", "Exploracione", true, 1, 7, List.of()));
        matches.save(new Match(10L, 2, LocalDate.of(2026, 10, 25), LocalTime.of(14, 0), "Pol.Municipal Concepción",
                "Salken FC", "Cultural Mayonesa", true, 1, 3, List.of()));

        // Jornada 3 (Jugada)

        matches.save(new Match(11L, 3, LocalDate.of(2026, 11, 8), LocalTime.of(10, 0), "Pol.Municipal Concepción",
                "Nueva Orleans", "Racing San Blas", true, 2, 3, List.of()));
        matches.save(new Match(12L, 3, LocalDate.of(2026, 11, 8), LocalTime.of(11, 0), "Pol.Municipal Concepción",
                "Cultural Mayonesa", "AOR Distrito XV", true, 0, 6, List.of()));
        matches.save(new Match(13L, 3, LocalDate.of(2026, 11, 8), LocalTime.of(12, 0), "Pol.Municipal Concepción",
                "Exploracione", "Salken FC", true, 4, 1, List.of()));
        matches.save(new Match(14L, 3, LocalDate.of(2026, 11, 8), LocalTime.of(13, 0), "Pol.Municipal Concepción",
                "Futbol Champagne", "Rayo patio FC", true, 9, 2, List.of()));
        matches.save(new Match(15L, 3, LocalDate.of(2027, 2, 14), LocalTime.of(11, 0), "Pol.Municipal Concepción",
                "Inter Galaxia FS", "Ratata CF", false, null, null,
                List.of()));

        // Jornada 4 (Jugada)
        matches.save(new Match(16L, 4, LocalDate.of(2026, 11, 15), LocalTime.of(10, 0), "Pol.Municipal Concepción",
                "CDE Amet", "Cultural Mayonesa", true, 3, 2, List.of()));
        matches.save(new Match(17L, 4, LocalDate.of(2026, 11, 15), LocalTime.of(11, 0), "Pol.Municipal Concepción",
                "Ratata CF", "Nueva Orleans", true, 1, 2, List.of()));
        matches.save(new Match(18L, 4, LocalDate.of(2026, 11, 15), LocalTime.of(12, 0), "Pol.Municipal Concepción",
                "Rayo patio FC", "Inter Galaxia FS", true, 1, 10, 
                List.of("Saúl Fernández (3)", "Martín Gordon (2)", "Álvaro García (2)", "Héctor Gutiérrez (1)", "Iván Ódena (1)")));
        matches.save(new Match(19L, 4, LocalDate.of(2027, 3, 21), LocalTime.of(11, 0), "Pol.Municipal Concepción",
                "Salken FC", "Futbol Champagne", false, null, null, List.of()));
        matches.save(new Match(20L, 4, LocalDate.of(2027, 2, 14), LocalTime.of(13, 0), "Pol.Municipal Concepción",
                "AOR Distrito XV", "Exploracione", false, null, null, List.of()));

        // Jornada 5 (Jugada)
        matches.save(new Match(21L, 5, LocalDate.of(2026, 11, 22), LocalTime.of(10, 0), "Polideportivo Moratalaz",
                "Racing San Blas", "Ratata CF", true, 4, 1, List.of()));
        matches.save(new Match(22L, 5, LocalDate.of(2026, 11, 22), LocalTime.of(11, 0), "Polideportivo Moratalaz",
                "Exploracione", "CDE Amet", true, 3, 1, List.of()));
        matches.save(new Match(23L, 5, LocalDate.of(2026, 11, 22), LocalTime.of(12, 0), "Polideportivo Moratalaz",
                "Futbol Champagne", "AOR Distrito XV", true, 1, 10, List.of()));
        matches.save(new Match(24L, 5, LocalDate.of(2026, 11, 22), LocalTime.of(13, 0), "Polideportivo Moratalaz",
                "Inter Galaxia FS", "Salken FC", true, 6, 3, 
                List.of("Saúl Fernández (2)", "Martín Gordon (1)", "Héctor Gutiérrez (1)", "Iván Ódena (1)")));
        matches.save(new Match(25L, 5, LocalDate.of(2026, 11, 22), LocalTime.of(14, 0), "Polideportivo Moratalaz",
                "Nueva Orleans", "Rayo patio FC", true, 4, 0, List.of()));

        // Jornada 6 (Jugada)
        matches.save(new Match(26L, 6, LocalDate.of(2026, 11, 29), LocalTime.of(10, 0), "Polideportivo Moratalaz",
                "Cultural Mayonesa", "Exploracione", true, 1, 2, List.of()));
        matches.save(new Match(27L, 6, LocalDate.of(2026, 11, 29), LocalTime.of(11, 0), "Polideportivo Moratalaz",
                "Rayo patio FC", "Racing San Blas", true, 0, 5, List.of()));
        matches.save(new Match(28L, 6, LocalDate.of(2026, 11, 29), LocalTime.of(12, 0), "Polideportivo Moratalaz",
                "Salken FC", "Nueva Orleans", true, 3, 3, List.of()));
        matches.save(new Match(29L, 6, LocalDate.of(2026, 11, 29), LocalTime.of(13, 0), "Polideportivo Moratalaz",
                "AOR Distrito XV", "Inter Galaxia FS", true, 6, 1, 
                List.of("Saúl Fernández (1)")));
        matches.save(new Match(30L, 6, LocalDate.of(2026, 11, 29), LocalTime.of(14, 0), "Polideportivo Moratalaz",
                "CDE Amet", "Futbol Champagne", true, 0, 2, List.of()));

        // Jornada 7
        matches.save(new Match(31L, 6, LocalDate.of(2026, 12, 13), LocalTime.of(10, 0), "Polideportivo Moratalaz",
                "Ratata CF", "Rayo patio FC", false, null, null, List.of()));
        matches.save(new Match(32L, 6, LocalDate.of(2026, 12, 13), LocalTime.of(11, 0), "Polideportivo Moratalaz",
                "Futbol Champagne", "Cultural Mayonesa", false, null, null, List.of()));
        matches.save(new Match(33L, 6, LocalDate.of(2026, 12, 13), LocalTime.of(12, 0), "Polideportivo Moratalaz",
                "Inter Galaxia FS", "CDE Amet", false, null, null, List.of()));
        matches.save(new Match(34L, 6, LocalDate.of(2026, 12, 13), LocalTime.of(13, 0), "Polideportivo Moratalaz",
                "Nueva Orleans", "AOR Distrito XV", false, null, null, 
                List.of()));
        matches.save(new Match(34L, 6, LocalDate.of(2026, 12, 13), LocalTime.of(14, 0), "Polideportivo Moratalaz",
                "Racing San Blas", "Salken FC", false, null, null, List.of()));
    }

    private static void loadStandings(TeamStandingRepository standings) {
        standings.save(new TeamStanding(1L, 1, "Aor Distrito XV", 4, 4, 0, 0, 30, 4, 12, List.of("V", "V", "V", "V"), false));
        standings.save(new TeamStanding(2L, 2, "Inter Galaxia FS", 5, 4, 0, 1, 30, 12, 12, List.of("V", "V", "V", "V", "D"), true));
        standings.save(new TeamStanding(3L, 3, "Exploracione", 5, 4, 0, 1, 17, 6, 12, List.of("D", "V", "V", "V", "V"), false));
        standings.save(new TeamStanding(4L, 4, "Racing San Blas", 5, 3, 1, 1, 15, 7, 10, List.of("E", "D", "V", "V", "V"), false));
        standings.save(new TeamStanding(5L, 5, "Futbol Champagne", 5, 3, 1, 1, 20, 15, 10, List.of("E", "V", "V", "D", "V"), false));
        standings.save(new TeamStanding(6L, 6, "Nueva Orleans", 5, 2, 1, 2, 12, 18, 7, List.of("D", "D", "V", "V", "E"), false));
        standings.save(new TeamStanding(7L, 7, "Cultural Mayonesa", 5, 2, 0, 3, 14, 13, 6, List.of("V", "V", "D", "D"), false));
        standings.save(new TeamStanding(8L, 8, "Ratata CF", 4, 1, 0, 3, 5, 13, 3, List.of("V", "D", "D", "D"), false));
        standings.save(new TeamStanding(9L, 9, "CDE Amet", 4, 1, 0, 3, 6, 15, 3, List.of("D", "V", "D", "D"), false));
        standings.save(new TeamStanding(10L, 10, "Salken FC", 4, 0, 1, 3, 8, 16, 1, List.of("D", "D", "D", "E"), false));
        standings.save(new TeamStanding(11L, 11, "Rayo Patio CF", 6, 0, 0, 6, 5, 43, 0, List.of("D", "D", "D", "D", "D", "D"), false));
    }

    private static void loadGallery(GalleryRepository gallery) {
        gallery.save(new Gallery(1L, "Jornada 6 vs AOR Distrito XV", "Jornada 6 · Derrota 6-1",
                "Ultimos 2 minutos de la 1ª parte", MediaType.VIDEO, "/assets/videos/Ultimos_2mins_J6_1p.mp4"));
        gallery.save(new Gallery(2L, "Foto oficial de la plantilla", "Temporada 2026/27",
                "Presentación del equipo antes del inicio de liga.", MediaType.PHOTO, "/assets/images/Foto_Del_Equipo1.jpg"));
        gallery.save(new Gallery(3L, "Jornada 6 vs AOR Distrito XV", "Jornada 6 · Derrota 6-1",
                "Ultimos 3 minutos de la 2ª parte.", MediaType.VIDEO, "/assets/videos/Ultimos_3mins_J6_2p.mp4"));
        gallery.save(new Gallery(4L, "Celebración Gol", "Jornada 5 · Victoria 6-3",
                "Celebracion de nuestro Capitán vs Salken FC", MediaType.PHOTO, "/assets/images/CelebracionGol.jpg"));
    }
}

package com.joyfe.interGalaxia_api;

import com.joyfe.interGalaxia_api.repository.GalleryRepository;
import com.joyfe.interGalaxia_api.repository.MatchRepository;
import com.joyfe.interGalaxia_api.repository.PlayerRepository;
import com.joyfe.interGalaxia_api.repository.TeamStandingRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

// Carga los datos de ejemplo al arrancar mientras trabajamos con repositorios en memoria.
@Component
public class DataLoader implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);

    private final PlayerRepository players;
    private final MatchRepository matches;
    private final TeamStandingRepository standings;
    private final GalleryRepository gallery;

    public DataLoader(
            PlayerRepository players,
            MatchRepository matches,
            TeamStandingRepository standings,
            GalleryRepository gallery) {
        this.players = players;
        this.matches = matches;
        this.standings = standings;
        this.gallery = gallery;
    }

    @Override
    public void run(ApplicationArguments args) {
        SampleData.load(players, matches, standings, gallery);
        log.info("Datos iniciales cargados: {} jugadores, {} partidos, {} equipos y {} elementos en galería",
                players.count(), matches.count(), standings.count(), gallery.count());
    }
}

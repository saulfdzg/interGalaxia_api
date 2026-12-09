package com.joyfe.interGalaxia_api.controller;

import com.joyfe.interGalaxia_api.dto.PageResponse;
import com.joyfe.interGalaxia_api.dto.PlayerRankingsResponse;
import com.joyfe.interGalaxia_api.dto.PlayerRequest;
import com.joyfe.interGalaxia_api.dto.PlayerResponse;
import com.joyfe.interGalaxia_api.dto.PlayerStatsRequest;
import com.joyfe.interGalaxia_api.dto.PlayerSummaryResponse;
import com.joyfe.interGalaxia_api.model.Position;
import com.joyfe.interGalaxia_api.service.PlayerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/jugadores")
@CrossOrigin(origins = "*")
public class PlayerController {

    private final PlayerService playerService;

    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    @GetMapping
    public ResponseEntity<PageResponse<PlayerSummaryResponse>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "8") int size,
            @RequestParam(required = false) Position posicion) {
        PageResponse<PlayerSummaryResponse> result = playerService.findAll(posicion, page, size);
        return ResponseEntity.ok()
                .header("X-Total-Count", String.valueOf(result.totalElements()))
                .body(result);
    }

    @GetMapping("/rankings")
    public PlayerRankingsResponse getRankings() {
        return playerService.getRankings();
    }

    @GetMapping("/{id}")
    public PlayerResponse findById(@PathVariable Long id) {
        return playerService.findById(id);
    }

    @PostMapping
    public ResponseEntity<PlayerResponse> create(@RequestBody PlayerRequest request) {
        PlayerResponse created = playerService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public PlayerResponse update(@PathVariable Long id, @RequestBody PlayerRequest request) {
        return playerService.update(id, request);
    }

    @PatchMapping("/{id}/estadisticas")
    public PlayerResponse addMatchStats(@PathVariable Long id, @RequestBody PlayerStatsRequest request) {
        return playerService.addMatchStats(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        playerService.delete(id);
    }
}

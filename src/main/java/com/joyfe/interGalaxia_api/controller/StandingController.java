package com.joyfe.interGalaxia_api.controller;

import com.joyfe.interGalaxia_api.dto.TeamStandingResponse;
import com.joyfe.interGalaxia_api.service.StandingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/clasificacion")
@CrossOrigin(origins = "*")
public class StandingController {

    private final StandingService standingService;

    public StandingController(StandingService standingService) {
        this.standingService = standingService;
    }

    @GetMapping
    public ResponseEntity<List<TeamStandingResponse>> findAll(
            @RequestParam(required = false) String search) {
        List<TeamStandingResponse> standings = standingService.findAll(search);
        return ResponseEntity.ok()
                .header("X-Total-Count", String.valueOf(standings.size()))
                .body(standings);
    }
}

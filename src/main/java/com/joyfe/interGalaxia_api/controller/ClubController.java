package com.joyfe.interGalaxia_api.controller;

import com.joyfe.interGalaxia_api.dto.ClubSummaryResponse;
import com.joyfe.interGalaxia_api.service.ClubService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/club")
@CrossOrigin(origins = "*")
public class ClubController {

    private final ClubService clubService;

    public ClubController(ClubService clubService) {
        this.clubService = clubService;
    }

    @GetMapping("/resumen")
    public ClubSummaryResponse getSummary() {
        return clubService.getSummary();
    }
}

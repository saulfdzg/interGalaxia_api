package com.joyfe.interGalaxia_api.controller;

import com.joyfe.interGalaxia_api.dto.MatchRequest;
import com.joyfe.interGalaxia_api.dto.MatchResponse;
import com.joyfe.interGalaxia_api.dto.MatchResultRequest;
import com.joyfe.interGalaxia_api.dto.MatchSummaryResponse;
import com.joyfe.interGalaxia_api.dto.MvpVoteRequest;
import com.joyfe.interGalaxia_api.dto.PageResponse;
import com.joyfe.interGalaxia_api.service.MatchService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/partidos")
@CrossOrigin(origins = "*")
public class MatchController {

    private final MatchService matchService;

    public MatchController(MatchService matchService) {
        this.matchService = matchService;
    }

    @GetMapping
    public ResponseEntity<PageResponse<MatchSummaryResponse>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "8") int size,
            @RequestParam(required = false) Integer jornada,
            @RequestParam(required = false) String estado,
            @RequestParam(defaultValue = "false") boolean soloClub) {
        PageResponse<MatchSummaryResponse> result = matchService.findAll(jornada, estado, soloClub, page, size);
        return ResponseEntity.ok()
                .header("X-Total-Count", String.valueOf(result.totalElements()))
                .body(result);
    }

    @GetMapping("/{id}")
    public MatchResponse findById(@PathVariable Long id) {
        return matchService.findById(id);
    }

    @PostMapping
    public ResponseEntity<MatchResponse> create(@RequestBody MatchRequest request) {
        MatchResponse created = matchService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PatchMapping("/{id}/resultado")
    public MatchResponse recordResult(@PathVariable Long id, @RequestBody MatchResultRequest request) {
        return matchService.recordResult(id, request);
    }

    @PostMapping("/{id}/mvp")
    public MatchResponse voteMvp(@PathVariable Long id, @RequestBody MvpVoteRequest request) {
        return matchService.voteMvp(id, request);
    }
}

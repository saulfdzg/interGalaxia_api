package com.joyfe.interGalaxia_api.controller;

import com.joyfe.interGalaxia_api.dto.GalleryRequest;
import com.joyfe.interGalaxia_api.dto.GalleryResponse;
import com.joyfe.interGalaxia_api.dto.PageResponse;
import com.joyfe.interGalaxia_api.model.MediaType;
import com.joyfe.interGalaxia_api.service.GalleryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/galeria")
@CrossOrigin(origins = "*")
public class GalleryController {

    private final GalleryService galleryService;

    public GalleryController(GalleryService galleryService) {
        this.galleryService = galleryService;
    }

    @GetMapping
    public ResponseEntity<PageResponse<GalleryResponse>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "6") int size,
            @RequestParam(required = false) MediaType tipo) {
        PageResponse<GalleryResponse> result = galleryService.findAll(tipo, page, size);
        return ResponseEntity.ok()
                .header("X-Total-Count", String.valueOf(result.totalElements()))
                .body(result);
    }

    @PostMapping
    public ResponseEntity<GalleryResponse> create(@RequestBody GalleryRequest request) {
        GalleryResponse created = galleryService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        galleryService.delete(id);
    }
}

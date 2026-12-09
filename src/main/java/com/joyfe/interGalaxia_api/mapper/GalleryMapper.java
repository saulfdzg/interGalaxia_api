package com.joyfe.interGalaxia_api.mapper;

import com.joyfe.interGalaxia_api.dto.GalleryRequest;
import com.joyfe.interGalaxia_api.dto.GalleryResponse;
import com.joyfe.interGalaxia_api.model.Gallery;
import org.springframework.stereotype.Component;

@Component
public class GalleryMapper {

    public Gallery toEntity(Long id, GalleryRequest request) {
        return new Gallery(
                id,
                request.title(),
                request.subtitle(),
                request.description(),
                request.type(),
                request.path());
    }

    public GalleryResponse toResponse(Gallery gallery) {
        return new GalleryResponse(
                gallery.getId(),
                gallery.getTitle(),
                gallery.getSubtitle(),
                gallery.getDescription(),
                gallery.getType(),
                gallery.getType().getValue(),
                gallery.getPath());
    }
}

package com.joyfe.interGalaxia_api.service;

import com.joyfe.interGalaxia_api.dto.GalleryRequest;
import com.joyfe.interGalaxia_api.dto.GalleryResponse;
import com.joyfe.interGalaxia_api.dto.PageResponse;
import com.joyfe.interGalaxia_api.exception.GalleryNotFoundException;
import com.joyfe.interGalaxia_api.mapper.GalleryMapper;
import com.joyfe.interGalaxia_api.model.Gallery;
import com.joyfe.interGalaxia_api.model.MediaType;
import com.joyfe.interGalaxia_api.repository.GalleryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GalleryService {

    private static final Logger log = LoggerFactory.getLogger(GalleryService.class);

    private final GalleryRepository galleryRepository;
    private final GalleryMapper galleryMapper;

    public GalleryService(GalleryRepository galleryRepository, GalleryMapper galleryMapper) {
        this.galleryRepository = galleryRepository;
        this.galleryMapper = galleryMapper;
    }

    public PageResponse<GalleryResponse> findAll(MediaType type, int page, int size) {
        List<Gallery> items = type == null
                ? galleryRepository.findAll()
                : galleryRepository.findByType(type);

        List<GalleryResponse> responses = items.stream()
                .map(galleryMapper::toResponse)
                .toList();

        return PaginationHelper.paginate(responses, page, size);
    }

    public GalleryResponse create(GalleryRequest request) {
        Gallery gallery = galleryMapper.toEntity(galleryRepository.nextId(), request);
        Gallery saved = galleryRepository.save(gallery);
        log.info("Nuevo elemento en galería: {}", saved);
        return galleryMapper.toResponse(saved);
    }

    public void delete(Long id) {
        if (!galleryRepository.deleteById(id)) {
            throw new GalleryNotFoundException(id);
        }
        log.info("Elemento eliminado de galería: {}", id);
    }
}

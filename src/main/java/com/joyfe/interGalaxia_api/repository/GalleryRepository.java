package com.joyfe.interGalaxia_api.repository;

import com.joyfe.interGalaxia_api.model.Gallery;
import com.joyfe.interGalaxia_api.model.MediaType;

import java.util.List;

public interface GalleryRepository extends Repository<Gallery, Long> {

    List<Gallery> findByType(MediaType type);

    Long nextId();
}

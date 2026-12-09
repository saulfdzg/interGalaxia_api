package com.joyfe.interGalaxia_api.model;

import java.util.Objects;

public class Gallery {

    private final Long id;
    private final String title;
    private final String subtitle;
    private final String description;
    private final MediaType type;
    private final String path;

    public Gallery(Long id, String title, String subtitle, String description, MediaType type, String path) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("El id del elemento debe ser positivo: " + id);
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("El título es obligatorio");
        }
        if (type == null) {
            throw new IllegalArgumentException("El tipo multimedia es obligatorio");
        }
        if (path == null || path.isBlank()) {
            throw new IllegalArgumentException("La ruta del recurso es obligatoria");
        }

        this.id = id;
        this.title = title.strip();
        this.subtitle = subtitle != null ? subtitle.strip() : "";
        this.description = description != null ? description.strip() : "";
        this.type = type;
        this.path = path.strip();
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public String getDescription() {
        return description;
    }

    public MediaType getType() {
        return type;
    }

    public String getPath() {
        return path;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Gallery other)) {
            return false;
        }
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Gallery[id=" + id + ", type=" + type + ", title=" + title + "]";
    }
}

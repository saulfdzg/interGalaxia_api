package com.joyfe.interGalaxia_api.model;

public enum MediaType {
    PHOTO("photo"),
    VIDEO("video");

    private final String value;

    MediaType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}

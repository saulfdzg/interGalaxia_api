package com.joyfe.interGalaxia_api.model;

// Enum con etiqueta para mostrar en la API y en el frontend
public enum Position {
    PORTERO("Portero"),
    CIERRE("Cierre"),
    ALA("Ala"),
    PIVOT("Pívot");

    private final String label;

    Position(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}

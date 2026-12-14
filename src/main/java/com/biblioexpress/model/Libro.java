package com.biblioexpress.model;

import lombok.Getter;

@Getter
public class Libro extends Material {

    private String autor;

    public Libro(String codigo, String titulo, boolean disponible, String autor) {
        super(codigo, titulo, disponible);
        this.autor = autor;
    }

    @Override
    public String getTipo() {
        return "LIBRO";
    }
}

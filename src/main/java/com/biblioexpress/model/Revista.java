package com.biblioexpress.model;

import lombok.Getter;

@Getter
public class Revista extends Material {

    private int numeroEdicion;

    public Revista(String codigo, String titulo, boolean disponible, int numeroEdicion) {
        super(codigo, titulo, disponible);
        this.numeroEdicion = numeroEdicion;
    }

    @Override
    public String getTipo() {
        return "REVISTA";
    }
}

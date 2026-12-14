package com.biblioexpress.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@AllArgsConstructor

public abstract class Material {

    private String codigo;
    private String titulo;

    @Setter
    private boolean disponible;

    public abstract String getTipo();
}

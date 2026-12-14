package com.biblioexpress.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public abstract class Socio {

    private int id;
    private String nombre;

    public abstract double aplicarBeneficio(double monto);

    public abstract String getTipo();
}

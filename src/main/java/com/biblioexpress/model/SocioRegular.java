package com.biblioexpress.model;

public class SocioRegular extends Socio {

    public SocioRegular(int id, String nombre) {
        super(id, nombre);
    }

    @Override
    public double aplicarBeneficio(double monto) {
        return monto;
    }

    @Override
    public String getTipo() {
        return "REGULAR";
    }
}

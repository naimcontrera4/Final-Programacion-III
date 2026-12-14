package com.biblioexpress.model;

public class SocioPremium extends Socio {

    public SocioPremium(int id, String nombre) {
        super(id, nombre);
    }

    @Override
    public double aplicarBeneficio(double monto) {
        return monto * 0.50;
    }

    @Override
    public String getTipo() {
        return "PREMIUM";
    }
}

package com.biblioexpress.strategy;

import org.springframework.stereotype.Component;

@Component("NORMAL")
public class MultaNormal implements MultaStrategy {

    @Override
    public double calcular(int diasAtraso) {
        return diasAtraso <= 0 ? 0.0 : diasAtraso * 100.0;
    }
}

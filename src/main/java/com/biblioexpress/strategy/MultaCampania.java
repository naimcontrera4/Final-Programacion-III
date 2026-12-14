package com.biblioexpress.strategy;

import org.springframework.stereotype.Component;

@Component("CAMPANIA")
public class MultaCampania implements MultaStrategy {

    @Override
    public double calcular(int diasAtraso) {
        return diasAtraso <= 0 ? 0.0 : diasAtraso * 60.0;
    }
}

package com.biblioexpress.service;

import org.springframework.stereotype.Service;

import com.biblioexpress.dto.DepurarDnisResponse;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class SocioService {

    public DepurarDnisResponse depurarDuplicados(List<String> dnis) {
        if (dnis == null || dnis.isEmpty()) {
            throw new IllegalArgumentException("La lista de DNIs no puede estar vacia.");
        }

        Set<String> vistos = new HashSet<>();
        List<String> unicos = new ArrayList<>();

        for (String dni : dnis) {
            if (dni == null || dni.trim().isEmpty()) {
                throw new IllegalArgumentException("La lista contiene un DNI vacio.");
            }
            String dniLimpio = dni.trim();
            if (!dniLimpio.matches("\\d+")) {
                throw new IllegalArgumentException("DNI invalido (solo numeros): " + dniLimpio);
            }
            if (vistos.add(dniLimpio)) {
                unicos.add(dniLimpio);
            }
        }

        return new DepurarDnisResponse(dnis.size(), unicos.size(), unicos);
    }
}

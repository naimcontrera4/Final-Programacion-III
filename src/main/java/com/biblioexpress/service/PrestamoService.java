package com.biblioexpress.service;

import com.biblioexpress.dto.MaterialDTO;
import com.biblioexpress.dto.PrestamoRequest;
import com.biblioexpress.dto.PrestamoResponse;
import com.biblioexpress.model.Libro;
import com.biblioexpress.model.Material;
import com.biblioexpress.model.Revista;
import com.biblioexpress.model.Socio;
import com.biblioexpress.repository.MaterialRepository;
import com.biblioexpress.repository.SocioRepository;
import com.biblioexpress.strategy.MultaStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PrestamoService {

    private final MaterialRepository materialRepository;
    private final SocioRepository socioRepository;
    private final Map<String, MultaStrategy> estrategias;
    private final Map<String, Integer> prestamosActivos = new HashMap<>();

    public PrestamoResponse prestar(PrestamoRequest request) {
        Material material = obtenerMaterial(request.getCodigoMaterial());
        Socio socio = obtenerSocio(request.getSocioId());

        if (!material.isDisponible()) {
            throw new IllegalArgumentException("El material ya se encuentra prestado.");
        }

        material.setDisponible(false);
        prestamosActivos.put(material.getCodigo(), socio.getId());

        return new PrestamoResponse(
                "Prestamo registrado correctamente",
                material.getCodigo(),
                material.getTitulo(),
                socio.getNombre(),
                socio.getTipo(),
                material.isDisponible()
        );
    }

    public PrestamoResponse devolver(PrestamoRequest request) {
        if (request.getDiasAtraso() < 0) {
            throw new IllegalArgumentException("Los dias de atraso no pueden ser negativos.");
        }

        Material material = obtenerMaterial(request.getCodigoMaterial());
        Socio socio = obtenerSocio(request.getSocioId());

        if (material.isDisponible()) {
            throw new IllegalArgumentException("El material no tiene un prestamo activo.");
        }

        Integer socioQueRetiro = prestamosActivos.get(material.getCodigo());
        if (socioQueRetiro != null && !socioQueRetiro.equals(socio.getId())) {
            throw new IllegalArgumentException("El material fue prestado al socio ID " + socioQueRetiro);
        }

        String nombreEstrategia = (request.getTipoMulta() == null || request.getTipoMulta().trim().isEmpty())
                ? "NORMAL"
                : request.getTipoMulta().trim().toUpperCase();

        MultaStrategy estrategiaActiva = estrategias.get(nombreEstrategia);
        if (estrategiaActiva == null) {
            throw new IllegalArgumentException("Estrategia invalida. Use: NORMAL, CAMPANIA o FIN_DE_SEMANA");
        }

        double multaBase = estrategiaActiva.calcular(request.getDiasAtraso());
        double multaFinal = socio.aplicarBeneficio(multaBase);

        material.setDisponible(true);
        prestamosActivos.remove(material.getCodigo());

        return new PrestamoResponse(
                "Devolucion procesada correctamente",
                material.getCodigo(),
                material.getTitulo(),
                socio.getNombre(),
                socio.getTipo(),
                request.getDiasAtraso(),
                nombreEstrategia,
                multaBase,
                multaFinal
        );
    }

    public List<MaterialDTO> obtenerDisponibles() {
        List<MaterialDTO> disponibles = new ArrayList<>();

        for (Material material : materialRepository.obtenerTodos()) {
            if (material != null && material.isDisponible()) {
                String autor = (material instanceof Libro) ? ((Libro) material).getAutor() : null;
                Integer edicion = (material instanceof Revista) ? ((Revista) material).getNumeroEdicion() : null;

                disponibles.add(new MaterialDTO(
                        material.getCodigo(),
                        material.getTitulo(),
                        material.getTipo(),
                        material.isDisponible(),
                        autor,
                        edicion
                ));
            }
        }
        return disponibles;
    }

    private Material obtenerMaterial(String codigoRaw) {
        if (codigoRaw == null || codigoRaw.trim().isEmpty()) {
            throw new IllegalArgumentException("El codigo del material es obligatorio.");
        }
        String codigo = codigoRaw.trim().toUpperCase();
        Material material = materialRepository.buscarPorCodigo(codigo);
        if (material == null) {
            throw new IllegalArgumentException("No existe un material con codigo: " + codigo);
        }
        return material;
    }

    private Socio obtenerSocio(Integer socioId) {
        if (socioId == null) {
            throw new IllegalArgumentException("El id del socio es obligatorio.");
        }
        Socio socio = socioRepository.buscarPorId(socioId);
        if (socio == null) {
            throw new IllegalArgumentException("No existe un socio con ID: " + socioId);
        }
        return socio;
    }
}

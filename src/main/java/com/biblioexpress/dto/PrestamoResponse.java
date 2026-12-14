package com.biblioexpress.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;

@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PrestamoResponse {

    private String mensaje;
    private String codigoMaterial;
    private String tituloMaterial;
    private String nombreSocio;
    private String tipoSocio;
    private Boolean disponible;
    private Integer diasAtraso;
    private String estrategia;
    private Double multaBase;
    private Double multaFinal;

    public PrestamoResponse(String mensaje, String codigoMaterial, String tituloMaterial,
                            String nombreSocio, String tipoSocio, boolean disponible) {
        this.mensaje = mensaje;
        this.codigoMaterial = codigoMaterial;
        this.tituloMaterial = tituloMaterial;
        this.nombreSocio = nombreSocio;
        this.tipoSocio = tipoSocio;
        this.disponible = disponible;
    }

    public PrestamoResponse(String mensaje, String codigoMaterial, String tituloMaterial,
                            String nombreSocio, String tipoSocio, int diasAtraso,
                            String estrategia, double multaBase, double multaFinal) {
        this.mensaje = mensaje;
        this.codigoMaterial = codigoMaterial;
        this.tituloMaterial = tituloMaterial;
        this.nombreSocio = nombreSocio;
        this.tipoSocio = tipoSocio;
        this.diasAtraso = diasAtraso;
        this.estrategia = estrategia;
        this.multaBase = multaBase;
        this.multaFinal = multaFinal;
    }
}

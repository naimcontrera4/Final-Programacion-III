package com.biblioexpress.dto;

import lombok.Data;

@Data
public class PrestamoRequest {

    private String codigoMaterial;
    private Integer socioId;
    private int diasAtraso;
    private String tipoMulta;
}

package com.biblioexpress.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MaterialDTO {

    private String codigo;
    private String titulo;
    private String tipo;
    private boolean disponible;
    private String autor;
    private Integer numeroEdicion;
}

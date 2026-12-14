package com.biblioexpress.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class DepurarDnisResponse {

    private int totalRecibidos;
    private int totalUnicos;
    private List<String> dnisUnicos;
}

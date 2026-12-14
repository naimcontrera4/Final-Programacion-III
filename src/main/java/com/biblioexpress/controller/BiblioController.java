package com.biblioexpress.controller;

import com.biblioexpress.dto.DepurarDnisRequest;
import com.biblioexpress.dto.DepurarDnisResponse;
import com.biblioexpress.dto.MaterialDTO;
import com.biblioexpress.dto.PrestamoRequest;
import com.biblioexpress.dto.PrestamoResponse;
import com.biblioexpress.service.PrestamoService;
import com.biblioexpress.service.SocioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class BiblioController {

    private final PrestamoService prestamoService;
    private final SocioService socioService;

    @PostMapping("/prestamos/prestar")
    public ResponseEntity<PrestamoResponse> prestar(@RequestBody PrestamoRequest request) {
        return ResponseEntity.ok(prestamoService.prestar(request));
    }

    @PostMapping("/prestamos/devolver")
    public ResponseEntity<PrestamoResponse> devolver(@RequestBody PrestamoRequest request) {
        return ResponseEntity.ok(prestamoService.devolver(request));
    }

    @GetMapping("/materiales/disponibles")
    public ResponseEntity<List<MaterialDTO>> obtenerDisponibles() {
        return ResponseEntity.ok(prestamoService.obtenerDisponibles());
    }

    @PostMapping("/socios/depurar-duplicados")
    public ResponseEntity<DepurarDnisResponse> depurarDuplicados(@RequestBody DepurarDnisRequest request) {
        return ResponseEntity.ok(socioService.depurarDuplicados(request.getDnis()));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> manejarError(IllegalArgumentException e) {
        Map<String, String> error = new HashMap<>();
        error.put("error", e.getMessage());
        return ResponseEntity.badRequest().body(error);
    }
}

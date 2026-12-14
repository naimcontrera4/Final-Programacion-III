package com.biblioexpress.repository;

import com.biblioexpress.model.Libro;
import com.biblioexpress.model.Material;
import com.biblioexpress.model.Revista;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class MaterialRepository {

    private final Map<String, Material> materiales = new HashMap<>();

    public MaterialRepository() {
        guardar(new Libro("LIB-001", "Clean Code", true, "Robert C. Martin"));
        guardar(new Libro("LIB-002", "Patrones de Diseno", true, "Erich Gamma"));
        guardar(new Libro("LIB-003", "El Aleph", true, "Jorge Luis Borges"));
        guardar(new Revista("REV-001", "National Geographic", true, 245));
        guardar(new Revista("REV-002", "Muy Interesante", true, 512));
    }

    public void guardar(Material material) {
        materiales.put(material.getCodigo(), material);
    }

    public Material buscarPorCodigo(String codigo) {
        return materiales.get(codigo);
    }

    public List<Material> obtenerTodos() {
        return new ArrayList<>(materiales.values());
    }
}

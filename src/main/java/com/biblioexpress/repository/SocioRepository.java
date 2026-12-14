package com.biblioexpress.repository;

import com.biblioexpress.model.Socio;
import com.biblioexpress.model.SocioPremium;
import com.biblioexpress.model.SocioRegular;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class SocioRepository {

    private final Map<Integer, Socio> socios = new HashMap<>();

    public SocioRepository() {
        guardar(new SocioRegular(1, "Juan Perez"));
        guardar(new SocioRegular(2, "Maria Gomez"));
        guardar(new SocioPremium(3, "Lucas Fernandez"));
        guardar(new SocioPremium(4, "Sofia Martinez"));
    }

    public void guardar(Socio socio) {
        socios.put(socio.getId(), socio);
    }

    public Socio buscarPorId(int id) {
        return socios.get(id);
    }
}

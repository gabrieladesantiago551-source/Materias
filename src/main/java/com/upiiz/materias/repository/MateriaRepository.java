package com.upiiz.materias.repository;

import com.upiiz.materias.models.Materia;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class MateriaRepository {

    private Map<Long, Materia> baseDatos = new HashMap<>();
    private Long contadorId = 1L;

    public List<Materia> obtenerTodas() {
        return new ArrayList<>(baseDatos.values());
    }

    public Materia guardar(Materia materia) {
        if (materia.getId() == null) {
            materia.setId(contadorId++);
        }
        baseDatos.put(materia.getId(), materia);
        return materia;
    }

    public Optional<Materia> buscarPorId(Long id) {
        return Optional.ofNullable(baseDatos.get(id));
    }

    public void eliminar(Long id) {
        baseDatos.remove(id);
    }
}
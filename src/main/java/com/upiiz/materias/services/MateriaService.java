package com.upiiz.materias.services;


import com.upiiz.materias.dto.MateriaDTO;
import com.upiiz.materias.models.Materia;


import java.util.List;

public interface MateriaService {

    List<Materia> listar();

    void crear(MateriaDTO dto);

    Materia obtenerPorId(Long id);

    void actualizar(Long id, MateriaDTO dto);

    void eliminar(Long id);
}
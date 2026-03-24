package com.upiiz.materias.services;

import com.upiiz.materias.dto.MateriaDTO;
import com.upiiz.materias.models.Materia;
import com.upiiz.materias.repository.MateriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MateriaServiceImpl implements MateriaService {

    private final MateriaRepository repository;

    public MateriaServiceImpl(MateriaRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Materia> listar() {
        return repository.obtenerTodas();
    }

    @Override
    public void crear(MateriaDTO dto) {
        Materia materia = new Materia(null, dto.getNombre(), dto.getCreditos());
        repository.guardar(materia);
    }

    @Override
    public Materia obtenerPorId(Long id) {
        return repository.buscarPorId(id).orElseThrow();
    }

    @Override
    public void actualizar(Long id, MateriaDTO dto) {
        Materia materia = obtenerPorId(id);
        materia.setNombre(dto.getNombre());
        materia.setCreditos(dto.getCreditos());
        repository.guardar(materia);
    }

    @Override
    public void eliminar(Long id) {
        repository.eliminar(id);
    }
}
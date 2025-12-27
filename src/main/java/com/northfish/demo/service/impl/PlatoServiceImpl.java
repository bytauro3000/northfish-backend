package com.northfish.demo.service.impl;

import com.northfish.demo.entity.Plato;
import com.northfish.demo.repository.PlatoRepository;
import com.northfish.demo.service.PlatoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PlatoServiceImpl implements PlatoService {

    @Autowired
    private PlatoRepository platoRepository;

    @Override
    public List<Plato> listarTodos() {
        return platoRepository.findAll();
    }

    @Override
    public List<Plato> listarPorCategoria(String categoria) {
        return platoRepository.findByCategoriaNombreIgnoreCase(categoria);
    }

    @Override
    public Plato guardar(Plato plato) {
        return platoRepository.save(plato);
    }

    // LÓGICA DE EDICIÓN
    @Override
    public Plato actualizar(Long id, Plato platoActualizado) {
        return platoRepository.findById(id).map(plato -> {
            plato.setNombre(platoActualizado.getNombre());
            plato.setPrecio(platoActualizado.getPrecio());
            plato.setImagenUrl(platoActualizado.getImagenUrl());
            plato.setCategoria(platoActualizado.getCategoria());
            return platoRepository.save(plato);
        }).orElseThrow(() -> new RuntimeException("Plato no encontrado con id: " + id));
    }
    
    @Override
    public void eliminar(Long id) {
        if (!platoRepository.existsById(id)) {
            throw new RuntimeException("Plato no encontrado con id: " + id);
        }
        platoRepository.deleteById(id);
    }

}
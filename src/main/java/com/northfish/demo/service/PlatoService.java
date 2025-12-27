package com.northfish.demo.service;

import com.northfish.demo.entity.Plato;
import java.util.List;

public interface PlatoService {
    List<Plato> listarTodos();
    List<Plato> listarPorCategoria(String categoria);
    Plato guardar(Plato plato);
    Plato actualizar(Long id, Plato plato);
    void eliminar(Long id);
}
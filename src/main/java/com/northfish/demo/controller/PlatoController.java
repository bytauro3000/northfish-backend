package com.northfish.demo.controller;

import com.northfish.demo.entity.Plato;
import com.northfish.demo.service.PlatoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/platos")
@CrossOrigin(origins = "*")
public class PlatoController {

    @Autowired
    private PlatoService platoService;

    @GetMapping
    public List<Plato> listar() {
        return platoService.listarTodos();
    }

    @GetMapping("/categoria/{nombre}")
    public List<Plato> listarPorCat(@PathVariable String nombre) {
        return platoService.listarPorCategoria(nombre);
    }

    @PostMapping
    public Plato registrar(@RequestBody Plato plato) {
        return platoService.guardar(plato);
    }

    // ENDPOINT PARA EDITAR
    @PutMapping("/{id}")
    public Plato editar(@PathVariable Long id, @RequestBody Plato plato) {
        return platoService.actualizar(id, plato);
    }
    
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        platoService.eliminar(id);
    }
}
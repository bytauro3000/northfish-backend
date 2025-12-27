package com.northfish.demo.repository;

import com.northfish.demo.entity.Plato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PlatoRepository extends JpaRepository<Plato, Long> {
    // Método para filtrar platos por el nombre de la categoría (útil para tus Tabs en iOS)
    List<Plato> findByCategoriaNombreIgnoreCase(String categoriaNombre);
}
package com.northfish.demo.entity;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "categorias")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nombre; // Ej: COCINA, BEBIDAS, POSTRES
}
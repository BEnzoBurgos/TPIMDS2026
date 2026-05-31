package com.bodypainting.tpi.kit.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "kits")
public class Kit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String descripcion;
    private Double precio;
    private Boolean activo;
}
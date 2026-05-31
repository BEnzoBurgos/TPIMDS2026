package com.bodypainting.tpi.producto.dto;

import lombok.Data;

@Data
public class ProductoResponseDTO {
    private Long id;
    private String nombre;
    private String marca;
    private Double precio;
    private Integer stock;
    private Integer stockMinimo;
    private Boolean activo;
    private Boolean stockBajo;
}
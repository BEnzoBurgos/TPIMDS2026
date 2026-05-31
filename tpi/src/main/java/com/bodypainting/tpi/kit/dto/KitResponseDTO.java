package com.bodypainting.tpi.kit.dto;

import lombok.Data;
import java.util.List;

@Data
public class KitResponseDTO {

    private Long id;
    private String nombre;
    private String descripcion;
    private Double precio;
    private Boolean activo;
    private List<ProductoEnKitDTO> productos;

    @Data
    //Clase interna (DTO anidado para mostrar los productos dentro del kit)
    public static class ProductoEnKitDTO {
        private Long id;
        private String nombre;
        private String marca;
    }
}
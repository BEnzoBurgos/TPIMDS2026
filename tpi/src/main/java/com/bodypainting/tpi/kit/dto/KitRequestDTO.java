package com.bodypainting.tpi.kit.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class KitRequestDTO {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    private String descripcion;

    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser mayor a 0")
    private Double precio;
}
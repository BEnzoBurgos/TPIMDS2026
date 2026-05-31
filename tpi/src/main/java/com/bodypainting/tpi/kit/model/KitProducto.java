package com.bodypainting.tpi.kit.model;

import com.bodypainting.tpi.producto.model.Producto;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "kit_productos")
public class KitProducto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "kit_id")
    private Kit kit;

    @ManyToOne
    @JoinColumn(name = "producto_id")
    private Producto producto;
}
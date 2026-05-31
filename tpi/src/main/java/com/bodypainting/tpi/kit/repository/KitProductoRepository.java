package com.bodypainting.tpi.kit.repository;

import com.bodypainting.tpi.kit.model.KitProducto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface KitProductoRepository extends JpaRepository<KitProducto, Long> {
    //Método para encontrar todos los productos asociados a un kit específico
    List<KitProducto> findByKitId(Long kitId);
    //Método para verificar si un producto ya está asociado a un kit
    boolean existsByKitIdAndProductoId(Long kitId, Long productoId);
}
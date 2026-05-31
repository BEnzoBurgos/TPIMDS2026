package com.bodypainting.tpi.kit.service;

import com.bodypainting.tpi.kit.dto.KitRequestDTO;
import com.bodypainting.tpi.kit.dto.KitResponseDTO;
import com.bodypainting.tpi.kit.model.Kit;
import com.bodypainting.tpi.kit.model.KitProducto;
import com.bodypainting.tpi.kit.repository.KitProductoRepository;
import com.bodypainting.tpi.kit.repository.KitRepository;
import com.bodypainting.tpi.producto.model.Producto;
import com.bodypainting.tpi.producto.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class KitService {

    private final KitRepository kitRepository;
    private final KitProductoRepository kitProductoRepository;
    private final ProductoRepository productoRepository;

    //HU-01: Crear kit
    public KitResponseDTO crearKit(KitRequestDTO dto) {
        Kit kit = new Kit();
        kit.setNombre(dto.getNombre());
        kit.setDescripcion(dto.getDescripcion());
        kit.setPrecio(dto.getPrecio());
        kit.setActivo(true);
        return toResponseDTO(kitRepository.save(kit));
    }

    //HU-01: Listar kits
    public List<KitResponseDTO> listarKits() {
        return kitRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    // HU-02: Agregar producto al kit
    public KitResponseDTO agregarProducto(Long kitId, Long productoId) {
        Kit kit = kitRepository.findById(kitId)
                .orElseThrow(() -> new RuntimeException("Kit no encontrado"));
        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        if (kitProductoRepository.existsByKitIdAndProductoId(kitId, productoId)) {
            throw new RuntimeException("El producto ya existe en el kit");
        }

        KitProducto kitProducto = new KitProducto();
        kitProducto.setKit(kit);
        kitProducto.setProducto(producto);
        kitProductoRepository.save(kitProducto);
        return toResponseDTO(kit);
    }

    // HU-02: Quitar producto del kit
    public KitResponseDTO quitarProducto(Long kitId, Long productoId) {
        Kit kit = kitRepository.findById(kitId)
                .orElseThrow(() -> new RuntimeException("Kit no encontrado"));

        List<KitProducto> productos = kitProductoRepository.findByKitId(kitId);
        if (productos.size() <= 1) {
            throw new RuntimeException("El kit debe tener al menos un producto");
        }

        kitProductoRepository.findByKitId(kitId).stream()
                .filter(kp -> kp.getProducto().getId().equals(productoId))
                .findFirst()
                .ifPresent(kitProductoRepository::delete);

        return toResponseDTO(kit);
    }

    // HU-03: Dar de baja kit
    public KitResponseDTO darDeBaja(Long kitId) {
        Kit kit = kitRepository.findById(kitId)
                .orElseThrow(() -> new RuntimeException("Kit no encontrado"));

        if (!kit.getActivo()) {
            throw new RuntimeException("El kit ya está inactivo");
        }

        kit.setActivo(false);
        return toResponseDTO(kitRepository.save(kit));
    }
    
    //De objeto a DTO (para mostrar los detalles del kit junto con sus productos)
    private KitResponseDTO toResponseDTO(Kit kit) {
        KitResponseDTO dto = new KitResponseDTO();
        dto.setId(kit.getId());
        dto.setNombre(kit.getNombre());
        dto.setDescripcion(kit.getDescripcion());
        dto.setPrecio(kit.getPrecio());
        dto.setActivo(kit.getActivo());
        dto.setProductos(kitProductoRepository.findByKitId(kit.getId())
                .stream()
                .map(kp -> {
                    KitResponseDTO.ProductoEnKitDTO p = new KitResponseDTO.ProductoEnKitDTO();
                    p.setId(kp.getProducto().getId());
                    p.setNombre(kp.getProducto().getNombre());
                    p.setMarca(kp.getProducto().getMarca());
                    return p;
                })
                .collect(Collectors.toList()));
        return dto;
    }
}

package com.bodypainting.tpi.producto.service;

import com.bodypainting.tpi.producto.dto.ProductoRequestDTO;
import com.bodypainting.tpi.producto.dto.ProductoResponseDTO;
import com.bodypainting.tpi.producto.model.Producto;
import com.bodypainting.tpi.producto.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;

    public List<ProductoResponseDTO> listarProductos() {
        return productoRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public ProductoResponseDTO crearProducto(ProductoRequestDTO dto) {
        Producto producto = new Producto();
        producto.setNombre(dto.getNombre());
        producto.setMarca(dto.getMarca());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());
        producto.setStockMinimo(dto.getStockMinimo());
        producto.setActivo(true);
        return toResponseDTO(productoRepository.save(producto));
    }
  
    private ProductoResponseDTO toResponseDTO(Producto p) {
        ProductoResponseDTO dto = new ProductoResponseDTO();
        dto.setId(p.getId());
        dto.setNombre(p.getNombre());
        dto.setMarca(p.getMarca());
        dto.setPrecio(p.getPrecio());
        dto.setStock(p.getStock());
        dto.setStockMinimo(p.getStockMinimo());
        dto.setActivo(p.getActivo());
        dto.setStockBajo(p.getStock() <= p.getStockMinimo());
        return dto;
        //este metodo convierte un producto a su DTO de respuesta, 
        //incluyendo la lógica para determinar si el stock está bajo
    }
}

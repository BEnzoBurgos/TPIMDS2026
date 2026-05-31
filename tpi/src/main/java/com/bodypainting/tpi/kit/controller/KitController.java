package com.bodypainting.tpi.kit.controller;

import com.bodypainting.tpi.kit.dto.KitRequestDTO;
import com.bodypainting.tpi.kit.dto.KitResponseDTO;
import com.bodypainting.tpi.kit.service.KitService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/kits")
@RequiredArgsConstructor
public class KitController {

    private final KitService kitService;

    // HU-01: Listar kits
    @GetMapping
    public ResponseEntity<List<KitResponseDTO>> listarKits() {
        return ResponseEntity.ok(kitService.listarKits());
    }

    // HU-01: Crear kit
    @PostMapping
    public ResponseEntity<KitResponseDTO> crearKit(
            @Valid @RequestBody KitRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(kitService.crearKit(dto));
    }

    // HU-02: Agregar producto al kit
    @PostMapping("/{kitId}/productos/{productoId}")
    public ResponseEntity<KitResponseDTO> agregarProducto(
            @PathVariable Long kitId,
            @PathVariable Long productoId) {
        return ResponseEntity.ok(kitService.agregarProducto(kitId, productoId));
    }

    // HU-02: Quitar producto del kit
    @DeleteMapping("/{kitId}/productos/{productoId}")
    public ResponseEntity<KitResponseDTO> quitarProducto(
            @PathVariable Long kitId,
            @PathVariable Long productoId) {
        return ResponseEntity.ok(kitService.quitarProducto(kitId, productoId));
    }

    // HU-03: Dar de baja kit
    @PatchMapping("/{kitId}/baja")
    public ResponseEntity<KitResponseDTO> darDeBaja(
            @PathVariable Long kitId) {
        return ResponseEntity.ok(kitService.darDeBaja(kitId));
    }
}

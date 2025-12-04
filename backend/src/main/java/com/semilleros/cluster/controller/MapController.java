package com.semilleros.cluster.controller;

import com.semilleros.cluster.dto.MapDataDTO;
import com.semilleros.cluster.dto.ProductorDTO;
import com.semilleros.cluster.entity.Usuario;
import com.semilleros.cluster.service.CultivoService;
import com.semilleros.cluster.service.MapService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/map")
@RequiredArgsConstructor
public class MapController {

    private final MapService mapService;
    private final CultivoService cultivoService;

    @GetMapping("/data")
    public ResponseEntity<MapDataDTO> getMapData(@AuthenticationPrincipal Usuario usuario) {
        return ResponseEntity.ok(mapService.getMapData(usuario));
    }

    @GetMapping("/mi-productor")
    @PreAuthorize("hasRole('PRODUCTOR')")
    public ResponseEntity<ProductorDTO> getMiProductor(@AuthenticationPrincipal Usuario usuario) {
        if (usuario.getProductor() == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(mapService.getProductorPropio(usuario.getProductor().getId()));
    }

    @GetMapping("/especies")
    public ResponseEntity<List<String>> getEspecies() {
        return ResponseEntity.ok(cultivoService.getEspecies());
    }

    @GetMapping("/variedades")
    public ResponseEntity<List<String>> getVariedades() {
        return ResponseEntity.ok(cultivoService.getVariedades());
    }

    @GetMapping("/ciclos")
    public ResponseEntity<List<String>> getCiclosProductivos() {
        return ResponseEntity.ok(cultivoService.getCiclosProductivos());
    }
}

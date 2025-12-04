package com.semilleros.cluster.controller;

import com.semilleros.cluster.dto.CultivoDTO;
import com.semilleros.cluster.dto.DistanciaDTO;
import com.semilleros.cluster.entity.Cultivo;
import com.semilleros.cluster.entity.Role;
import com.semilleros.cluster.entity.Usuario;
import com.semilleros.cluster.service.CultivoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cultivos")
@RequiredArgsConstructor
public class CultivoController {

    private final CultivoService cultivoService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'TECNICO')")
    public ResponseEntity<List<CultivoDTO>> getAllCultivos() {
        return ResponseEntity.ok(cultivoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CultivoDTO> getCultivo(@PathVariable Long id, @AuthenticationPrincipal Usuario usuario) {
        Cultivo cultivo = cultivoService.findById(id);
        boolean isAdminOrTecnico = usuario.getRole() == Role.ADMIN || usuario.getRole() == Role.TECNICO;
        boolean isOwnCultivo = usuario.getProductor() != null &&
                cultivo.getProductor().getId().equals(usuario.getProductor().getId());
        if (!isAdminOrTecnico && !isOwnCultivo) {
            return ResponseEntity.status(403).build();
        }
        return ResponseEntity.ok(cultivoService.toDTO(cultivo));
    }

    @GetMapping("/productor/{productorId}")
    public ResponseEntity<List<CultivoDTO>> getCultivosByProductor(@PathVariable Long productorId, @AuthenticationPrincipal Usuario usuario) {
        boolean isAdminOrTecnico = usuario.getRole() == Role.ADMIN || usuario.getRole() == Role.TECNICO;
        boolean isOwnProductor = usuario.getProductor() != null && usuario.getProductor().getId().equals(productorId);
        if (!isAdminOrTecnico && !isOwnProductor) {
            return ResponseEntity.status(403).build();
        }
        return ResponseEntity.ok(cultivoService.findByProductorId(productorId));
    }

    @PostMapping
    public ResponseEntity<CultivoDTO> createCultivo(@Valid @RequestBody CultivoDTO dto, @AuthenticationPrincipal Usuario usuario) {
        boolean isAdminOrTecnico = usuario.getRole() == Role.ADMIN || usuario.getRole() == Role.TECNICO;
        boolean isOwnProductor = usuario.getProductor() != null && usuario.getProductor().getId().equals(dto.getProductorId());
        if (!isAdminOrTecnico && !isOwnProductor) {
            return ResponseEntity.status(403).build();
        }
        return ResponseEntity.ok(cultivoService.createCultivo(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CultivoDTO> updateCultivo(@PathVariable Long id, @Valid @RequestBody CultivoDTO dto, @AuthenticationPrincipal Usuario usuario) {
        Cultivo cultivo = cultivoService.findById(id);
        boolean isAdminOrTecnico = usuario.getRole() == Role.ADMIN || usuario.getRole() == Role.TECNICO;
        boolean isOwnCultivo = usuario.getProductor() != null &&
                cultivo.getProductor().getId().equals(usuario.getProductor().getId());
        if (!isAdminOrTecnico && !isOwnCultivo) {
            return ResponseEntity.status(403).build();
        }
        return ResponseEntity.ok(cultivoService.updateCultivo(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCultivo(@PathVariable Long id, @AuthenticationPrincipal Usuario usuario) {
        Cultivo cultivo = cultivoService.findById(id);
        boolean isAdminOrTecnico = usuario.getRole() == Role.ADMIN || usuario.getRole() == Role.TECNICO;
        boolean isOwnCultivo = usuario.getProductor() != null &&
                cultivo.getProductor().getId().equals(usuario.getProductor().getId());
        if (!isAdminOrTecnico && !isOwnCultivo) {
            return ResponseEntity.status(403).build();
        }
        cultivoService.deactivateCultivo(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/distancias")
    @PreAuthorize("hasAnyRole('ADMIN', 'TECNICO')")
    public ResponseEntity<List<DistanciaDTO>> getDistancias(@PathVariable Long id) {
        return ResponseEntity.ok(cultivoService.calcularDistancias(id));
    }
}

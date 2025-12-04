package com.semilleros.cluster.controller;

import com.semilleros.cluster.dto.CreateProductorRequest;
import com.semilleros.cluster.dto.ProductorDTO;
import com.semilleros.cluster.entity.Role;
import com.semilleros.cluster.entity.Usuario;
import com.semilleros.cluster.service.ProductorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productores")
@RequiredArgsConstructor
public class ProductorController {

    private final ProductorService productorService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'TECNICO')")
    public ResponseEntity<List<ProductorDTO>> getAllProductores() {
        return ResponseEntity.ok(productorService.findAllComplete());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductorDTO> getProductor(@PathVariable Long id, @AuthenticationPrincipal Usuario usuario) {
        boolean isAdminOrTecnico = usuario.getRole() == Role.ADMIN || usuario.getRole() == Role.TECNICO;
        boolean isOwnProductor = usuario.getProductor() != null && usuario.getProductor().getId().equals(id);
        if (!isAdminOrTecnico && !isOwnProductor) {
            return ResponseEntity.status(403).build();
        }
        return ResponseEntity.ok(productorService.toDTO(productorService.findById(id)));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductorDTO> createProductor(@Valid @RequestBody CreateProductorRequest request) {
        return ResponseEntity.ok(productorService.createProductorSinUsuario(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductorDTO> updateProductor(@PathVariable Long id, @Valid @RequestBody CreateProductorRequest request, @AuthenticationPrincipal Usuario usuario) {
        boolean isAdminOrTecnico = usuario.getRole() == Role.ADMIN || usuario.getRole() == Role.TECNICO;
        boolean isOwnProductor = usuario.getProductor() != null && usuario.getProductor().getId().equals(id);
        if (!isAdminOrTecnico && !isOwnProductor) {
            return ResponseEntity.status(403).build();
        }
        return ResponseEntity.ok(productorService.updateProductor(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteProductor(@PathVariable Long id) {
        productorService.deactivateProductor(id);
        return ResponseEntity.noContent().build();
    }
}

package com.semilleros.cluster.service;

import com.semilleros.cluster.dto.*;
import com.semilleros.cluster.entity.Role;
import com.semilleros.cluster.entity.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MapService {

    private final ProductorService productorService;
    private final CultivoService cultivoService;

    /**
     * Obtiene los datos del mapa según el rol del usuario.
     * - Admin/Técnico: datos completos
     * - Productor: datos ofuscados
     */
    public MapDataDTO getMapData(Usuario usuario) {
        boolean isAdminOrTecnico = usuario.getRole() == Role.ADMIN || usuario.getRole() == Role.TECNICO;

        List<?> productores;
        List<?> cultivos;

        if (isAdminOrTecnico) {
            productores = productorService.findAllComplete();
            cultivos = cultivoService.findAll();
        } else {
            productores = productorService.findAllOfuscado();
            cultivos = cultivoService.findAllOfuscado();
        }

        return MapDataDTO.builder()
                .productores(productores)
                .cultivos(cultivos)
                .especies(cultivoService.getEspecies())
                .variedades(cultivoService.getVariedades())
                .ciclosProductivos(cultivoService.getCiclosProductivos())
                .centroMapa(CentroMapaDTO.mendozaDefault())
                .build();
    }

    /**
     * Obtiene los datos de un productor específico para su propia visualización.
     */
    public ProductorDTO getProductorPropio(Long productorId) {
        return productorService.toDTO(productorService.findById(productorId));
    }
}

package com.semilleros.cluster.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para el centro inicial del mapa.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CentroMapaDTO {

    private Double latitud;
    private Double longitud;
    private Integer zoom;

    // Centro por defecto: Mendoza, Argentina
    public static CentroMapaDTO mendozaDefault() {
        return CentroMapaDTO.builder()
                .latitud(-32.8895)
                .longitud(-68.8458)
                .zoom(10)
                .build();
    }
}

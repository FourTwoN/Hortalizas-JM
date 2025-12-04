package com.semilleros.cluster.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO que contiene todos los datos necesarios para renderizar el mapa.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MapDataDTO {

    private List<?> productores; // ProductorDTO o ProductorOfuscadoDTO según el rol
    private List<?> cultivos;    // CultivoDTO o CultivoOfuscadoDTO según el rol
    private List<String> especies;
    private List<String> variedades;
    private List<String> ciclosProductivos;
    private CentroMapaDTO centroMapa;
}

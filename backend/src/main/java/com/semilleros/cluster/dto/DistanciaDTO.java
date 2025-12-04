package com.semilleros.cluster.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para representar la distancia entre dos cultivos.
 * Solo visible para administradores y técnicos.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DistanciaDTO {

    private Long cultivoOrigenId;
    private String cultivoOrigenVariedad;
    private String productorOrigenNombre;
    private String productorOrigenCodigo;

    private Long cultivoDestinoId;
    private String cultivoDestinoVariedad;
    private String productorDestinoNombre;
    private String productorDestinoCodigo;

    private Double distanciaMetros;
    private Double distanciaKm;

    private Boolean cumpleDistanciaMinima;
    private Double distanciaMinimaRequerida; // En metros
}

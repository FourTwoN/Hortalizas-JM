package com.semilleros.cluster.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO para vista ofuscada de cultivos.
 * Solo muestra información geográfica y tipo de cultivo, sin datos del productor.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CultivoOfuscadoDTO {

    private Long id;
    private String productorCodigo; // Solo el código numérico
    private String variedad;
    private String especie;
    private BigDecimal latitud;
    private BigDecimal longitud;
    private String poligono;
    private String cicloProductivo;
}

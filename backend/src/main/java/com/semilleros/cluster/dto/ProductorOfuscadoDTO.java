package com.semilleros.cluster.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO para vista ofuscada de productores.
 * Solo muestra el código y los cultivos sin información personal.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductorOfuscadoDTO {

    private Long id;
    private String codigo; // Solo el código numérico (ej: "001")
    private List<CultivoOfuscadoDTO> cultivos;
}

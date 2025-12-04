package com.semilleros.cluster.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CultivoDTO {

    private Long id;

    private Long productorId;
    private String productorCodigo;
    private String productorNombre;

    @NotBlank(message = "La variedad es requerida")
    private String variedad;

    @NotBlank(message = "La especie es requerida")
    private String especie;

    private BigDecimal superficieHectareas;

    @NotNull(message = "La latitud es requerida")
    private BigDecimal latitud;

    @NotNull(message = "La longitud es requerida")
    private BigDecimal longitud;

    private String poligono; // JSON string con coordenadas del polígono

    private LocalDate fechaSiembra;
    private LocalDate fechaCosechaEstimada;
    private String cicloProductivo;
    private String observaciones;
    private Boolean activo;
    private LocalDateTime fechaCreacion;
}

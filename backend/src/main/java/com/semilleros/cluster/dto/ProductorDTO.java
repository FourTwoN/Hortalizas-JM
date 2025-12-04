package com.semilleros.cluster.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductorDTO {

    private Long id;
    private String codigo;
    private String nombre;
    private String apellido;
    private String razonSocial;
    private String cuit;
    private String telefono;
    private String email;
    private String direccion;
    private String localidad;
    private Boolean activo;
    private LocalDateTime fechaCreacion;
    private List<CultivoDTO> cultivos;
}

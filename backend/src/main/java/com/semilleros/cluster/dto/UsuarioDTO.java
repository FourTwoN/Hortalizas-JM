package com.semilleros.cluster.dto;

import com.semilleros.cluster.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDTO {

    private Long id;
    private String email;
    private String nombre;
    private String apellido;
    private Role role;
    private Boolean activo;
    private Long productorId;
    private String productorCodigo;
    private LocalDateTime fechaCreacion;
}

package com.semilleros.cluster.dto.auth;

import com.semilleros.cluster.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {

    private String token;
    private String tipo;
    private Long usuarioId;
    private String email;
    private String nombre;
    private String apellido;
    private Role role;
    private Long productorId;
    private String productorCodigo;
}

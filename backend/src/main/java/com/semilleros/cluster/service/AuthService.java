package com.semilleros.cluster.service;

import com.semilleros.cluster.dto.auth.AuthResponse;
import com.semilleros.cluster.dto.auth.LoginRequest;
import com.semilleros.cluster.dto.auth.RegisterRequest;
import com.semilleros.cluster.entity.Usuario;
import com.semilleros.cluster.repository.UsuarioRepository;
import com.semilleros.cluster.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("El email ya está registrado");
        }

        Usuario usuario = Usuario.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .nombre(request.getNombre())
                .apellido(request.getApellido())
                .role(request.getRole())
                .activo(true)
                .build();

        usuarioRepository.save(usuario);
        String jwtToken = jwtService.generateToken(usuario);
        return buildAuthResponse(usuario, jwtToken);
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        Usuario usuario = usuarioRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!usuario.getActivo()) {
            throw new RuntimeException("Usuario desactivado");
        }

        String jwtToken = jwtService.generateToken(usuario);
        return buildAuthResponse(usuario, jwtToken);
    }

    private AuthResponse buildAuthResponse(Usuario usuario, String token) {
        return AuthResponse.builder()
                .token(token)
                .tipo("Bearer")
                .usuarioId(usuario.getId())
                .email(usuario.getEmail())
                .nombre(usuario.getNombre())
                .apellido(usuario.getApellido())
                .role(usuario.getRole())
                .productorId(usuario.getProductor() != null ? usuario.getProductor().getId() : null)
                .productorCodigo(usuario.getProductor() != null ? usuario.getProductor().getCodigo() : null)
                .build();
    }
}

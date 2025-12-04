package com.semilleros.cluster.service;

import com.semilleros.cluster.dto.UsuarioDTO;
import com.semilleros.cluster.dto.auth.RegisterRequest;
import com.semilleros.cluster.entity.Role;
import com.semilleros.cluster.entity.Usuario;
import com.semilleros.cluster.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public Usuario createUsuario(RegisterRequest request) {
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

        return usuarioRepository.save(usuario);
    }

    public Usuario findByEmail(String email) {
        return usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    public Usuario findById(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    public List<UsuarioDTO> findAll() {
        return usuarioRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<UsuarioDTO> findByRole(Role role) {
        return usuarioRepository.findByRole(role).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public UsuarioDTO updateUsuario(Long id, UsuarioDTO dto) {
        Usuario usuario = findById(id);

        usuario.setNombre(dto.getNombre());
        usuario.setApellido(dto.getApellido());
        if (dto.getActivo() != null) {
            usuario.setActivo(dto.getActivo());
        }

        return toDTO(usuarioRepository.save(usuario));
    }

    @Transactional
    public void deactivateUsuario(Long id) {
        Usuario usuario = findById(id);
        usuario.setActivo(false);
        usuarioRepository.save(usuario);
    }

    public UsuarioDTO toDTO(Usuario usuario) {
        return UsuarioDTO.builder()
                .id(usuario.getId())
                .email(usuario.getEmail())
                .nombre(usuario.getNombre())
                .apellido(usuario.getApellido())
                .role(usuario.getRole())
                .activo(usuario.getActivo())
                .productorId(usuario.getProductor() != null ? usuario.getProductor().getId() : null)
                .productorCodigo(usuario.getProductor() != null ? usuario.getProductor().getCodigo() : null)
                .fechaCreacion(usuario.getFechaCreacion())
                .build();
    }
}

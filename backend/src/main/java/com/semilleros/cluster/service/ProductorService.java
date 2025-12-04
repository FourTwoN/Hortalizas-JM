package com.semilleros.cluster.service;

import com.semilleros.cluster.dto.*;
import com.semilleros.cluster.entity.Productor;
import com.semilleros.cluster.entity.Usuario;
import com.semilleros.cluster.repository.ProductorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductorService {

    private final ProductorRepository productorRepository;
    private final CultivoService cultivoService;

    public Productor findById(Long id) {
        return productorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Productor no encontrado"));
    }

    public Productor findByUsuarioId(Long usuarioId) {
        return productorRepository.findByUsuarioId(usuarioId)
                .orElseThrow(() -> new RuntimeException("Productor no encontrado para este usuario"));
    }

    public List<ProductorDTO> findAllComplete() {
        return productorRepository.findAllActiveWithCultivos().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<ProductorOfuscadoDTO> findAllOfuscado() {
        return productorRepository.findAllActiveWithCultivos().stream()
                .map(this::toOfuscadoDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public ProductorDTO createProductor(CreateProductorRequest request, Usuario usuario) {
        String codigo = generateNextCodigo();

        Productor productor = Productor.builder()
                .codigo(codigo)
                .nombre(request.getNombre())
                .apellido(request.getApellido())
                .razonSocial(request.getRazonSocial())
                .cuit(request.getCuit())
                .telefono(request.getTelefono())
                .email(request.getEmail())
                .direccion(request.getDireccion())
                .localidad(request.getLocalidad())
                .usuario(usuario)
                .activo(true)
                .build();

        return toDTO(productorRepository.save(productor));
    }

    @Transactional
    public ProductorDTO createProductorSinUsuario(CreateProductorRequest request) {
        String codigo = generateNextCodigo();

        Productor productor = Productor.builder()
                .codigo(codigo)
                .nombre(request.getNombre())
                .apellido(request.getApellido())
                .razonSocial(request.getRazonSocial())
                .cuit(request.getCuit())
                .telefono(request.getTelefono())
                .email(request.getEmail())
                .direccion(request.getDireccion())
                .localidad(request.getLocalidad())
                .activo(true)
                .build();

        return toDTO(productorRepository.save(productor));
    }

    @Transactional
    public ProductorDTO updateProductor(Long id, CreateProductorRequest request) {
        Productor productor = findById(id);

        productor.setNombre(request.getNombre());
        productor.setApellido(request.getApellido());
        productor.setRazonSocial(request.getRazonSocial());
        productor.setCuit(request.getCuit());
        productor.setTelefono(request.getTelefono());
        productor.setEmail(request.getEmail());
        productor.setDireccion(request.getDireccion());
        productor.setLocalidad(request.getLocalidad());

        return toDTO(productorRepository.save(productor));
    }

    @Transactional
    public void deactivateProductor(Long id) {
        Productor productor = findById(id);
        productor.setActivo(false);
        productorRepository.save(productor);
    }

    private String generateNextCodigo() {
        Integer maxCodigo = productorRepository.findMaxCodigoNumerico();
        int nextCodigo = (maxCodigo != null ? maxCodigo : 0) + 1;
        return String.format("%03d", nextCodigo);
    }

    public ProductorDTO toDTO(Productor productor) {
        return ProductorDTO.builder()
                .id(productor.getId())
                .codigo(productor.getCodigo())
                .nombre(productor.getNombre())
                .apellido(productor.getApellido())
                .razonSocial(productor.getRazonSocial())
                .cuit(productor.getCuit())
                .telefono(productor.getTelefono())
                .email(productor.getEmail())
                .direccion(productor.getDireccion())
                .localidad(productor.getLocalidad())
                .activo(productor.getActivo())
                .fechaCreacion(productor.getFechaCreacion())
                .cultivos(productor.getCultivos().stream()
                        .filter(c -> c.getActivo())
                        .map(cultivoService::toDTO)
                        .collect(Collectors.toList()))
                .build();
    }

    public ProductorOfuscadoDTO toOfuscadoDTO(Productor productor) {
        return ProductorOfuscadoDTO.builder()
                .id(productor.getId())
                .codigo(productor.getCodigo())
                .cultivos(productor.getCultivos().stream()
                        .filter(c -> c.getActivo())
                        .map(cultivoService::toOfuscadoDTO)
                        .collect(Collectors.toList()))
                .build();
    }
}

package com.semilleros.cluster.service;

import com.semilleros.cluster.dto.CultivoDTO;
import com.semilleros.cluster.dto.CultivoOfuscadoDTO;
import com.semilleros.cluster.dto.DistanciaDTO;
import com.semilleros.cluster.entity.Cultivo;
import com.semilleros.cluster.entity.Productor;
import com.semilleros.cluster.repository.CultivoRepository;
import com.semilleros.cluster.repository.ProductorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CultivoService {

    private final CultivoRepository cultivoRepository;
    private final ProductorRepository productorRepository;

    // Distancia mínima por defecto en metros (puede variar según especie)
    private static final double DISTANCIA_MINIMA_DEFAULT = 1000.0;

    public Cultivo findById(Long id) {
        return cultivoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cultivo no encontrado"));
    }

    public List<CultivoDTO> findAll() {
        return cultivoRepository.findAllActiveWithProductor().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<CultivoOfuscadoDTO> findAllOfuscado() {
        return cultivoRepository.findAllActiveWithProductor().stream()
                .map(this::toOfuscadoDTO)
                .collect(Collectors.toList());
    }

    public List<CultivoDTO> findByProductorId(Long productorId) {
        return cultivoRepository.findByProductorIdAndActivoTrue(productorId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public CultivoDTO createCultivo(CultivoDTO dto) {
        Productor productor = productorRepository.findById(dto.getProductorId())
                .orElseThrow(() -> new RuntimeException("Productor no encontrado"));

        Cultivo cultivo = Cultivo.builder()
                .productor(productor)
                .variedad(dto.getVariedad())
                .especie(dto.getEspecie())
                .superficieHectareas(dto.getSuperficieHectareas())
                .latitud(dto.getLatitud())
                .longitud(dto.getLongitud())
                .poligono(dto.getPoligono())
                .fechaSiembra(dto.getFechaSiembra())
                .fechaCosechaEstimada(dto.getFechaCosechaEstimada())
                .cicloProductivo(dto.getCicloProductivo())
                .observaciones(dto.getObservaciones())
                .activo(true)
                .build();

        return toDTO(cultivoRepository.save(cultivo));
    }

    @Transactional
    public CultivoDTO updateCultivo(Long id, CultivoDTO dto) {
        Cultivo cultivo = findById(id);

        cultivo.setVariedad(dto.getVariedad());
        cultivo.setEspecie(dto.getEspecie());
        cultivo.setSuperficieHectareas(dto.getSuperficieHectareas());
        cultivo.setLatitud(dto.getLatitud());
        cultivo.setLongitud(dto.getLongitud());
        cultivo.setPoligono(dto.getPoligono());
        cultivo.setFechaSiembra(dto.getFechaSiembra());
        cultivo.setFechaCosechaEstimada(dto.getFechaCosechaEstimada());
        cultivo.setCicloProductivo(dto.getCicloProductivo());
        cultivo.setObservaciones(dto.getObservaciones());

        return toDTO(cultivoRepository.save(cultivo));
    }

    @Transactional
    public void deactivateCultivo(Long id) {
        Cultivo cultivo = findById(id);
        cultivo.setActivo(false);
        cultivoRepository.save(cultivo);
    }

    public List<String> getEspecies() {
        return cultivoRepository.findDistinctEspecies();
    }

    public List<String> getVariedades() {
        return cultivoRepository.findDistinctVariedades();
    }

    public List<String> getCiclosProductivos() {
        return cultivoRepository.findDistinctCiclosProductivos();
    }

    /**
     * Calcula las distancias entre un cultivo y todos los demás cultivos activos.
     * Solo disponible para administradores y técnicos.
     */
    public List<DistanciaDTO> calcularDistancias(Long cultivoId) {
        Cultivo cultivoOrigen = findById(cultivoId);
        List<Cultivo> otrosCultivos = cultivoRepository.findAllActiveWithProductor().stream()
                .filter(c -> !c.getId().equals(cultivoId))
                .collect(Collectors.toList());

        List<DistanciaDTO> distancias = new ArrayList<>();

        for (Cultivo cultivoDestino : otrosCultivos) {
            double distanciaMetros = calcularDistanciaHaversine(
                    cultivoOrigen.getLatitud().doubleValue(),
                    cultivoOrigen.getLongitud().doubleValue(),
                    cultivoDestino.getLatitud().doubleValue(),
                    cultivoDestino.getLongitud().doubleValue()
            );

            distancias.add(DistanciaDTO.builder()
                    .cultivoOrigenId(cultivoOrigen.getId())
                    .cultivoOrigenVariedad(cultivoOrigen.getVariedad())
                    .productorOrigenNombre(cultivoOrigen.getProductor().getNombreCompleto())
                    .productorOrigenCodigo(cultivoOrigen.getProductor().getCodigo())
                    .cultivoDestinoId(cultivoDestino.getId())
                    .cultivoDestinoVariedad(cultivoDestino.getVariedad())
                    .productorDestinoNombre(cultivoDestino.getProductor().getNombreCompleto())
                    .productorDestinoCodigo(cultivoDestino.getProductor().getCodigo())
                    .distanciaMetros(distanciaMetros)
                    .distanciaKm(distanciaMetros / 1000)
                    .distanciaMinimaRequerida(DISTANCIA_MINIMA_DEFAULT)
                    .cumpleDistanciaMinima(distanciaMetros >= DISTANCIA_MINIMA_DEFAULT)
                    .build());
        }

        // Ordenar por distancia ascendente
        distancias.sort((d1, d2) -> Double.compare(d1.getDistanciaMetros(), d2.getDistanciaMetros()));

        return distancias;
    }

    /**
     * Calcula la distancia entre dos puntos usando la fórmula de Haversine.
     * @return distancia en metros
     */
    private double calcularDistanciaHaversine(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371000; // Radio de la Tierra en metros

        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);

        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return R * c;
    }

    public CultivoDTO toDTO(Cultivo cultivo) {
        return CultivoDTO.builder()
                .id(cultivo.getId())
                .productorId(cultivo.getProductor().getId())
                .productorCodigo(cultivo.getProductor().getCodigo())
                .productorNombre(cultivo.getProductor().getNombreCompleto())
                .variedad(cultivo.getVariedad())
                .especie(cultivo.getEspecie())
                .superficieHectareas(cultivo.getSuperficieHectareas())
                .latitud(cultivo.getLatitud())
                .longitud(cultivo.getLongitud())
                .poligono(cultivo.getPoligono())
                .fechaSiembra(cultivo.getFechaSiembra())
                .fechaCosechaEstimada(cultivo.getFechaCosechaEstimada())
                .cicloProductivo(cultivo.getCicloProductivo())
                .observaciones(cultivo.getObservaciones())
                .activo(cultivo.getActivo())
                .fechaCreacion(cultivo.getFechaCreacion())
                .build();
    }

    public CultivoOfuscadoDTO toOfuscadoDTO(Cultivo cultivo) {
        return CultivoOfuscadoDTO.builder()
                .id(cultivo.getId())
                .productorCodigo(cultivo.getProductor().getCodigo())
                .variedad(cultivo.getVariedad())
                .especie(cultivo.getEspecie())
                .latitud(cultivo.getLatitud())
                .longitud(cultivo.getLongitud())
                .poligono(cultivo.getPoligono())
                .cicloProductivo(cultivo.getCicloProductivo())
                .build();
    }
}

package com.semilleros.cluster.repository;

import com.semilleros.cluster.entity.Cultivo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CultivoRepository extends JpaRepository<Cultivo, Long> {

    List<Cultivo> findByProductorId(Long productorId);

    List<Cultivo> findByActivoTrue();

    List<Cultivo> findByProductorIdAndActivoTrue(Long productorId);

    List<Cultivo> findByEspecieAndActivoTrue(String especie);

    List<Cultivo> findByVariedadContainingIgnoreCaseAndActivoTrue(String variedad);

    List<Cultivo> findByCicloProductivoAndActivoTrue(String cicloProductivo);

    @Query("SELECT c FROM Cultivo c JOIN FETCH c.productor WHERE c.activo = true")
    List<Cultivo> findAllActiveWithProductor();

    @Query("SELECT DISTINCT c.especie FROM Cultivo c WHERE c.activo = true ORDER BY c.especie")
    List<String> findDistinctEspecies();

    @Query("SELECT DISTINCT c.variedad FROM Cultivo c WHERE c.activo = true ORDER BY c.variedad")
    List<String> findDistinctVariedades();

    @Query("SELECT DISTINCT c.cicloProductivo FROM Cultivo c WHERE c.activo = true AND c.cicloProductivo IS NOT NULL ORDER BY c.cicloProductivo DESC")
    List<String> findDistinctCiclosProductivos();

    // Buscar cultivos cercanos (para cálculo de distancias)
    @Query(value = """
        SELECT c.* FROM cultivos c
        WHERE c.activo = true
        AND c.id != :cultivoId
        AND (
            6371 * acos(
                cos(radians(:lat)) * cos(radians(c.latitud)) *
                cos(radians(c.longitud) - radians(:lng)) +
                sin(radians(:lat)) * sin(radians(c.latitud))
            )
        ) <= :radioKm
        ORDER BY (
            6371 * acos(
                cos(radians(:lat)) * cos(radians(c.latitud)) *
                cos(radians(c.longitud) - radians(:lng)) +
                sin(radians(:lat)) * sin(radians(c.latitud))
            )
        )
        """, nativeQuery = true)
    List<Cultivo> findCultivosCercanosEnRadio(
            @Param("cultivoId") Long cultivoId,
            @Param("lat") double latitud,
            @Param("lng") double longitud,
            @Param("radioKm") double radioKm
    );
}

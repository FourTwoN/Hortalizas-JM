package com.semilleros.cluster.repository;

import com.semilleros.cluster.entity.Productor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductorRepository extends JpaRepository<Productor, Long> {

    Optional<Productor> findByCodigo(String codigo);

    Optional<Productor> findByUsuarioId(Long usuarioId);

    boolean existsByCodigo(String codigo);

    List<Productor> findByActivoTrue();

    @Query(value = "SELECT MAX(CAST(codigo AS integer)) FROM productores WHERE codigo SIMILAR TO '[0-9]+'", nativeQuery = true)
    Integer findMaxCodigoNumerico();

    @Query("SELECT p FROM Productor p LEFT JOIN FETCH p.cultivos WHERE p.id = :id")
    Optional<Productor> findByIdWithCultivos(Long id);

    @Query("SELECT DISTINCT p FROM Productor p LEFT JOIN FETCH p.cultivos WHERE p.activo = true")
    List<Productor> findAllActiveWithCultivos();
}

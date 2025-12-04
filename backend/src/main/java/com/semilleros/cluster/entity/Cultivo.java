package com.semilleros.cluster.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "cultivos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cultivo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "productor_id", nullable = false)
    private Productor productor;

    @Column(nullable = false)
    private String variedad; // Variedad del cultivo (ej: "Tomate Cherry", "Pimiento Rojo")

    @Column(nullable = false)
    private String especie; // Especie (ej: "Tomate", "Pimiento", "Zapallo")

    @Column(name = "superficie_hectareas", precision = 10, scale = 4)
    private BigDecimal superficieHectareas;

    // Coordenadas del punto central
    @Column(nullable = false, precision = 10, scale = 7)
    private BigDecimal latitud;

    @Column(nullable = false, precision = 10, scale = 7)
    private BigDecimal longitud;

    // Polígono almacenado como JSON string con array de coordenadas
    // Formato: [{"lat": -32.xxx, "lng": -68.xxx}, ...]
    @Column(columnDefinition = "TEXT")
    private String poligono;

    @Column(name = "fecha_siembra")
    private LocalDate fechaSiembra;

    @Column(name = "fecha_cosecha_estimada")
    private LocalDate fechaCosechaEstimada;

    @Column(name = "ciclo_productivo")
    private String cicloProductivo; // Ej: "2024-2025"

    private String observaciones;

    @Column(nullable = false)
    @Builder.Default
    private Boolean activo = true;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;

    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
        fechaActualizacion = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        fechaActualizacion = LocalDateTime.now();
    }
}

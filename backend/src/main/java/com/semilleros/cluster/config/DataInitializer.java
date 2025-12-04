package com.semilleros.cluster.config;

import com.semilleros.cluster.entity.Cultivo;
import com.semilleros.cluster.entity.Productor;
import com.semilleros.cluster.entity.Role;
import com.semilleros.cluster.entity.Usuario;
import com.semilleros.cluster.repository.CultivoRepository;
import com.semilleros.cluster.repository.ProductorRepository;
import com.semilleros.cluster.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final ProductorRepository productorRepository;
    private final CultivoRepository cultivoRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (usuarioRepository.count() == 0) {
            log.info("Inicializando datos de demostración...");
            createDemoData();
            log.info("Datos de demostración creados exitosamente");
        }
    }

    private void createDemoData() {
        // Crear usuario administrador
        Usuario admin = Usuario.builder()
                .email("admin@semilleros.com")
                .password(passwordEncoder.encode("admin123"))
                .nombre("Administrador")
                .apellido("Sistema")
                .role(Role.ADMIN)
                .activo(true)
                .build();
        usuarioRepository.save(admin);

        // Crear usuario técnico
        Usuario tecnico = Usuario.builder()
                .email("tecnico@semilleros.com")
                .password(passwordEncoder.encode("tecnico123"))
                .nombre("Juan")
                .apellido("Técnico")
                .role(Role.TECNICO)
                .activo(true)
                .build();
        usuarioRepository.save(tecnico);

        // Crear productores de demostración
        for (int i = 1; i <= 5; i++) {
            Usuario usuarioProductor = Usuario.builder()
                    .email("productor" + i + "@semilleros.com")
                    .password(passwordEncoder.encode("productor123"))
                    .nombre("Productor")
                    .apellido("Número " + i)
                    .role(Role.PRODUCTOR)
                    .activo(true)
                    .build();
            usuarioRepository.save(usuarioProductor);

            Productor productor = Productor.builder()
                    .codigo(String.format("%03d", i))
                    .nombre("Productor")
                    .apellido("Número " + i)
                    .email("productor" + i + "@semilleros.com")
                    .telefono("261555000" + i)
                    .direccion("Calle " + i + " #100")
                    .localidad("Mendoza")
                    .usuario(usuarioProductor)
                    .activo(true)
                    .build();
            productorRepository.save(productor);

            // Crear cultivos para cada productor
            createCultivosForProductor(productor, i);
        }
    }

    private void createCultivosForProductor(Productor productor, int index) {
        String[] especies = {"Tomate", "Pimiento", "Zapallo", "Melón", "Sandía"};
        String[] variedades = {"Híbrido Premium", "Variedad Local", "Exportación", "Orgánico", "Tradicional"};

        // Coordenadas base en Mendoza
        double baseLat = -32.8895;
        double baseLng = -68.8458;

        for (int j = 1; j <= 3; j++) {
            double lat = baseLat + (index * 0.02) + (j * 0.005);
            double lng = baseLng + (index * 0.015) + (j * 0.003);

            String poligono = String.format(
                "[{\"lat\": %.6f, \"lng\": %.6f}, {\"lat\": %.6f, \"lng\": %.6f}, {\"lat\": %.6f, \"lng\": %.6f}, {\"lat\": %.6f, \"lng\": %.6f}]",
                lat - 0.001, lng - 0.001,
                lat - 0.001, lng + 0.001,
                lat + 0.001, lng + 0.001,
                lat + 0.001, lng - 0.001
            );

            Cultivo cultivo = Cultivo.builder()
                    .productor(productor)
                    .especie(especies[(index + j) % especies.length])
                    .variedad(variedades[(index + j) % variedades.length])
                    .superficieHectareas(BigDecimal.valueOf(1.5 + (j * 0.5)))
                    .latitud(BigDecimal.valueOf(lat))
                    .longitud(BigDecimal.valueOf(lng))
                    .poligono(poligono)
                    .fechaSiembra(LocalDate.now().minusMonths(2))
                    .fechaCosechaEstimada(LocalDate.now().plusMonths(4))
                    .cicloProductivo("2024-2025")
                    .observaciones("Cultivo de demostración " + j)
                    .activo(true)
                    .build();
            cultivoRepository.save(cultivo);
        }
    }
}

# Sistema de Gestión y Visualización Georreferenciada
## Clúster de Semilleros de Mendoza

Sistema MVP para la gestión y visualización georreferenciada de cultivos de semillas hortícolas.

## Características

- **Mapa Interactivo**: Visualización satelital con Google Maps API
- **Gestión de Productores**: Registro y administración de productores del clúster
- **Registro de Cultivos**: Georreferenciación de parcelas con polígonos
- **Cálculo de Distancias**: Verificación de distancias mínimas entre cultivos
- **Control de Acceso por Roles**:
  - **Administrador/Técnico**: Acceso completo a todos los datos y distancias
  - **Productor**: Vista ofuscada con códigos numéricos, sin datos personales de otros productores

## Tecnologías

- **Backend**: Java 17 + Spring Boot 3.2
- **Frontend**: React 18 + TypeScript + Vite
- **Base de Datos**: PostgreSQL 15
- **Mapas**: Google Maps API
- **Contenedores**: Docker + Docker Compose

## Requisitos Previos

- Docker y Docker Compose
- API Key de Google Maps (para funcionalidad de mapas)

## Instalación y Ejecución

### 1. Clonar el repositorio

```bash
git clone <repository-url>
cd Hortalizas-JM
```

### 2. Configurar variables de entorno

```bash
cp .env.example .env
# Editar .env y agregar tu API Key de Google Maps
```

### 3. Ejecutar con Docker Compose

```bash
docker-compose up --build
```

### 4. Acceder a la aplicación

- **Frontend**: http://localhost
- **Backend API**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui.html

## Usuarios de Demostración

| Rol | Email | Contraseña |
|-----|-------|------------|
| Admin | admin@semilleros.com | admin123 |
| Técnico | tecnico@semilleros.com | tecnico123 |
| Productor | productor1@semilleros.com | productor123 |

## Desarrollo Local

### Backend

```bash
cd backend
./mvnw spring-boot:run
```

### Frontend

```bash
cd frontend
npm install
npm run dev
```

## Estructura del Proyecto

```
├── backend/                 # API Spring Boot
│   ├── src/
│   │   └── main/
│   │       ├── java/       # Código fuente Java
│   │       └── resources/  # Configuración
│   ├── Dockerfile
│   └── pom.xml
├── frontend/               # Aplicación React
│   ├── src/
│   │   ├── api/           # Llamadas API
│   │   ├── components/    # Componentes React
│   │   ├── pages/         # Páginas
│   │   ├── store/         # Estado global (Zustand)
│   │   └── types/         # Tipos TypeScript
│   ├── Dockerfile
│   └── package.json
├── docker-compose.yml
└── README.md
```

## API Endpoints

### Autenticación
- `POST /api/auth/login` - Iniciar sesión
- `POST /api/auth/register` - Registrar usuario (solo admin)

### Mapa
- `GET /api/map/data` - Obtener datos del mapa según rol

### Productores
- `GET /api/productores` - Listar productores (admin/técnico)
- `POST /api/productores` - Crear productor (admin)
- `PUT /api/productores/{id}` - Actualizar productor

### Cultivos
- `GET /api/cultivos` - Listar cultivos
- `POST /api/cultivos` - Crear cultivo
- `PUT /api/cultivos/{id}` - Actualizar cultivo
- `GET /api/cultivos/{id}/distancias` - Calcular distancias (admin/técnico)

## Licencia

Propiedad de 42N - Desarrollo de Software

export type Role = 'ADMIN' | 'TECNICO' | 'PRODUCTOR';

export interface Usuario {
  id: number;
  email: string;
  nombre: string;
  apellido: string;
  role: Role;
  activo: boolean;
  productorId?: number;
  productorCodigo?: string;
  fechaCreacion: string;
}

export interface AuthResponse {
  token: string;
  tipo: string;
  usuarioId: number;
  email: string;
  nombre: string;
  apellido: string;
  role: Role;
  productorId?: number;
  productorCodigo?: string;
}

export interface Productor {
  id: number;
  codigo: string;
  nombre: string;
  apellido: string;
  razonSocial?: string;
  cuit?: string;
  telefono?: string;
  email?: string;
  direccion?: string;
  localidad?: string;
  activo: boolean;
  fechaCreacion: string;
  cultivos: Cultivo[];
}

export interface ProductorOfuscado {
  id: number;
  codigo: string;
  cultivos: CultivoOfuscado[];
}

export interface Cultivo {
  id: number;
  productorId: number;
  productorCodigo: string;
  productorNombre: string;
  variedad: string;
  especie: string;
  superficieHectareas?: number;
  latitud: number;
  longitud: number;
  poligono?: string;
  fechaSiembra?: string;
  fechaCosechaEstimada?: string;
  cicloProductivo?: string;
  observaciones?: string;
  activo: boolean;
  fechaCreacion: string;
}

export interface CultivoOfuscado {
  id: number;
  productorCodigo: string;
  variedad: string;
  especie: string;
  latitud: number;
  longitud: number;
  poligono?: string;
  cicloProductivo?: string;
}

export interface Distancia {
  cultivoOrigenId: number;
  cultivoOrigenVariedad: string;
  productorOrigenNombre: string;
  productorOrigenCodigo: string;
  cultivoDestinoId: number;
  cultivoDestinoVariedad: string;
  productorDestinoNombre: string;
  productorDestinoCodigo: string;
  distanciaMetros: number;
  distanciaKm: number;
  cumpleDistanciaMinima: boolean;
  distanciaMinimaRequerida: number;
}

export interface CentroMapa {
  latitud: number;
  longitud: number;
  zoom: number;
}

export interface MapData {
  productores: Productor[] | ProductorOfuscado[];
  cultivos: Cultivo[] | CultivoOfuscado[];
  especies: string[];
  variedades: string[];
  ciclosProductivos: string[];
  centroMapa: CentroMapa;
}

export interface Coordenada {
  lat: number;
  lng: number;
}

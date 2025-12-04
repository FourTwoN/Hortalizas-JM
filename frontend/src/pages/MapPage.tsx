import { useEffect, useState } from 'react';
import { GoogleMap, LoadScript, Marker, Polygon, InfoWindow } from '@react-google-maps/api';
import toast from 'react-hot-toast';
import { useAuthStore } from '../store/authStore';
import { useMapStore } from '../store/mapStore';
import { getMapData, getDistancias } from '../api/map';
import { Cultivo, CultivoOfuscado, Distancia, Coordenada } from '../types';
import FilterPanel from '../components/FilterPanel';
import CultivoInfoPanel from '../components/CultivoInfoPanel';
import DistanciasPanel from '../components/DistanciasPanel';

const GOOGLE_MAPS_API_KEY = import.meta.env.VITE_GOOGLE_MAPS_API_KEY || '';

const mapContainerStyle = {
  width: '100%',
  height: '100%',
};

const defaultCenter = {
  lat: -32.8895,
  lng: -68.8458,
};

const getMapOptions = (): google.maps.MapOptions => ({
  mapTypeId: 'satellite',
  mapTypeControl: true,
  mapTypeControlOptions: {
    position: window.google?.maps?.ControlPosition?.TOP_RIGHT,
  },
  fullscreenControl: true,
  streetViewControl: false,
});

export default function MapPage() {
  const { isAdmin, isTecnico } = useAuthStore();
  const { mapData, setMapData, selectedCultivo, setSelectedCultivo, filtroEspecie, filtroVariedad, filtroCiclo, setLoading, setError } = useMapStore();
  const [distancias, setDistancias] = useState<Distancia[]>([]);
  const [showDistancias, setShowDistancias] = useState(false);
  const [mapLoaded, setMapLoaded] = useState(false);

  const canViewFullData = isAdmin || isTecnico;

  useEffect(() => {
    loadMapData();
  }, []);

  const loadMapData = async () => {
    setLoading(true);
    try {
      const data = await getMapData();
      setMapData(data);
    } catch (error) {
      console.error('Error loading map data:', error);
      setError('Error al cargar los datos del mapa');
      toast.error('Error al cargar los datos del mapa');
    } finally {
      setLoading(false);
    }
  };

  const handleCultivoClick = async (cultivo: Cultivo | CultivoOfuscado) => {
    setSelectedCultivo(cultivo);
    setShowDistancias(false);

    if (canViewFullData) {
      try {
        const dist = await getDistancias(cultivo.id);
        setDistancias(dist);
      } catch (error) {
        console.error('Error loading distancias:', error);
      }
    }
  };

  const getFilteredCultivos = () => {
    if (!mapData) return [];

    return mapData.cultivos.filter((cultivo) => {
      if (filtroEspecie && cultivo.especie !== filtroEspecie) return false;
      if (filtroVariedad && cultivo.variedad !== filtroVariedad) return false;
      if (filtroCiclo && cultivo.cicloProductivo !== filtroCiclo) return false;
      return true;
    });
  };

  const parsePoligono = (poligonoStr: string | undefined): Coordenada[] => {
    if (!poligonoStr) return [];
    try {
      return JSON.parse(poligonoStr);
    } catch {
      return [];
    }
  };

  const getColorByEspecie = (especie: string): string => {
    const colors: Record<string, string> = {
      'Tomate': '#ef4444',
      'Pimiento': '#f97316',
      'Zapallo': '#eab308',
      'Melón': '#22c55e',
      'Sandía': '#06b6d4',
    };
    return colors[especie] || '#8b5cf6';
  };

  const center = mapData?.centroMapa
    ? { lat: mapData.centroMapa.latitud, lng: mapData.centroMapa.longitud }
    : defaultCenter;

  const filteredCultivos = getFilteredCultivos();

  if (!GOOGLE_MAPS_API_KEY) {
    return (
      <div className="h-full flex items-center justify-center bg-gray-100">
        <div className="text-center p-8 bg-white rounded-lg shadow-lg max-w-md">
          <svg className="mx-auto h-16 w-16 text-yellow-500" fill="none" viewBox="0 0 24 24" stroke="currentColor">
            <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-3L13.732 4c-.77-1.333-2.694-1.333-3.464 0L3.34 16c-.77 1.333.192 3 1.732 3z" />
          </svg>
          <h3 className="mt-4 text-lg font-medium text-gray-900">API Key de Google Maps no configurada</h3>
          <p className="mt-2 text-sm text-gray-500">
            Configure la variable de entorno VITE_GOOGLE_MAPS_API_KEY con su API Key de Google Maps.
          </p>
          <div className="mt-4 p-3 bg-gray-100 rounded text-xs text-left font-mono">
            VITE_GOOGLE_MAPS_API_KEY=your_api_key_here
          </div>
        </div>
      </div>
    );
  }

  return (
    <div className="h-full flex">
      <FilterPanel />

      <div className="flex-1 relative">
        <LoadScript googleMapsApiKey={GOOGLE_MAPS_API_KEY} onLoad={() => setMapLoaded(true)}>
          <GoogleMap
            mapContainerStyle={mapContainerStyle}
            center={center}
            zoom={mapData?.centroMapa?.zoom || 10}
            options={mapLoaded ? getMapOptions() : undefined}
          >
            {filteredCultivos.map((cultivo) => {
              const poligono = parsePoligono(cultivo.poligono);
              const color = getColorByEspecie(cultivo.especie);

              return (
                <div key={cultivo.id}>
                  {poligono.length > 0 ? (
                    <Polygon
                      paths={poligono}
                      options={{
                        fillColor: color,
                        fillOpacity: 0.35,
                        strokeColor: color,
                        strokeOpacity: 0.8,
                        strokeWeight: 2,
                      }}
                      onClick={() => handleCultivoClick(cultivo)}
                    />
                  ) : null}
                  <Marker
                    position={{ lat: cultivo.latitud, lng: cultivo.longitud }}
                    onClick={() => handleCultivoClick(cultivo)}
                    icon={mapLoaded && window.google ? {
                      path: window.google.maps.SymbolPath.CIRCLE,
                      scale: 8,
                      fillColor: color,
                      fillOpacity: 1,
                      strokeColor: '#ffffff',
                      strokeWeight: 2,
                    } : undefined}
                  />
                </div>
              );
            })}

            {selectedCultivo && (
              <InfoWindow
                position={{ lat: selectedCultivo.latitud, lng: selectedCultivo.longitud }}
                onCloseClick={() => setSelectedCultivo(null)}
              >
                <div className="p-2 min-w-[200px]">
                  <h3 className="font-bold text-gray-900">{selectedCultivo.variedad}</h3>
                  <p className="text-sm text-gray-600">{selectedCultivo.especie}</p>
                  <p className="text-sm text-gray-500 mt-1">
                    Código: {selectedCultivo.productorCodigo}
                  </p>
                  {canViewFullData && 'productorNombre' in selectedCultivo && (
                    <p className="text-sm text-gray-500">
                      Productor: {selectedCultivo.productorNombre}
                    </p>
                  )}
                  {canViewFullData && (
                    <button
                      onClick={() => setShowDistancias(true)}
                      className="mt-2 text-sm text-primary-600 hover:text-primary-800"
                    >
                      Ver distancias
                    </button>
                  )}
                </div>
              </InfoWindow>
            )}
          </GoogleMap>
        </LoadScript>

        <div className="absolute bottom-4 left-4 bg-white p-3 rounded-lg shadow-lg">
          <h4 className="text-sm font-medium text-gray-700 mb-2">Leyenda</h4>
          <div className="space-y-1 text-xs">
            {['Tomate', 'Pimiento', 'Zapallo', 'Melón', 'Sandía'].map((especie) => (
              <div key={especie} className="flex items-center">
                <div
                  className="w-3 h-3 rounded-full mr-2"
                  style={{ backgroundColor: getColorByEspecie(especie) }}
                />
                <span>{especie}</span>
              </div>
            ))}
          </div>
        </div>
      </div>

      {selectedCultivo && canViewFullData && (
        <CultivoInfoPanel
          cultivo={selectedCultivo as Cultivo}
          onClose={() => setSelectedCultivo(null)}
        />
      )}

      {showDistancias && canViewFullData && (
        <DistanciasPanel
          distancias={distancias}
          onClose={() => setShowDistancias(false)}
        />
      )}
    </div>
  );
}

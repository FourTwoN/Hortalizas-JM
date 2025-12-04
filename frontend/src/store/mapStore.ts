import { create } from 'zustand';
import { MapData, Cultivo, CultivoOfuscado } from '../types';

interface MapState {
  mapData: MapData | null;
  selectedCultivo: Cultivo | CultivoOfuscado | null;
  filtroEspecie: string | null;
  filtroVariedad: string | null;
  filtroCiclo: string | null;
  isLoading: boolean;
  error: string | null;
  setMapData: (data: MapData) => void;
  setSelectedCultivo: (cultivo: Cultivo | CultivoOfuscado | null) => void;
  setFiltroEspecie: (especie: string | null) => void;
  setFiltroVariedad: (variedad: string | null) => void;
  setFiltroCiclo: (ciclo: string | null) => void;
  setLoading: (loading: boolean) => void;
  setError: (error: string | null) => void;
  clearFilters: () => void;
}

export const useMapStore = create<MapState>((set) => ({
  mapData: null,
  selectedCultivo: null,
  filtroEspecie: null,
  filtroVariedad: null,
  filtroCiclo: null,
  isLoading: false,
  error: null,

  setMapData: (data) => set({ mapData: data }),
  setSelectedCultivo: (cultivo) => set({ selectedCultivo: cultivo }),
  setFiltroEspecie: (especie) => set({ filtroEspecie: especie }),
  setFiltroVariedad: (variedad) => set({ filtroVariedad: variedad }),
  setFiltroCiclo: (ciclo) => set({ filtroCiclo: ciclo }),
  setLoading: (loading) => set({ isLoading: loading }),
  setError: (error) => set({ error }),
  clearFilters: () => set({ filtroEspecie: null, filtroVariedad: null, filtroCiclo: null }),
}));

import api from './axios';
import { MapData, Productor, Cultivo, Distancia } from '../types';

export const getMapData = async (): Promise<MapData> => {
  const response = await api.get<MapData>('/map/data');
  return response.data;
};

export const getEspecies = async (): Promise<string[]> => {
  const response = await api.get<string[]>('/map/especies');
  return response.data;
};

export const getVariedades = async (): Promise<string[]> => {
  const response = await api.get<string[]>('/map/variedades');
  return response.data;
};

export const getCiclosProductivos = async (): Promise<string[]> => {
  const response = await api.get<string[]>('/map/ciclos');
  return response.data;
};

export const getProductores = async (): Promise<Productor[]> => {
  const response = await api.get<Productor[]>('/productores');
  return response.data;
};

export const getProductor = async (id: number): Promise<Productor> => {
  const response = await api.get<Productor>(`/productores/${id}`);
  return response.data;
};

export const createProductor = async (data: Partial<Productor>): Promise<Productor> => {
  const response = await api.post<Productor>('/productores', data);
  return response.data;
};

export const updateProductor = async (id: number, data: Partial<Productor>): Promise<Productor> => {
  const response = await api.put<Productor>(`/productores/${id}`, data);
  return response.data;
};

export const getCultivos = async (): Promise<Cultivo[]> => {
  const response = await api.get<Cultivo[]>('/cultivos');
  return response.data;
};

export const getCultivo = async (id: number): Promise<Cultivo> => {
  const response = await api.get<Cultivo>(`/cultivos/${id}`);
  return response.data;
};

export const createCultivo = async (data: Partial<Cultivo>): Promise<Cultivo> => {
  const response = await api.post<Cultivo>('/cultivos', data);
  return response.data;
};

export const updateCultivo = async (id: number, data: Partial<Cultivo>): Promise<Cultivo> => {
  const response = await api.put<Cultivo>(`/cultivos/${id}`, data);
  return response.data;
};

export const deleteCultivo = async (id: number): Promise<void> => {
  await api.delete(`/cultivos/${id}`);
};

export const getDistancias = async (cultivoId: number): Promise<Distancia[]> => {
  const response = await api.get<Distancia[]>(`/cultivos/${cultivoId}/distancias`);
  return response.data;
};

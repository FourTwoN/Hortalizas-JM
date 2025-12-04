import { create } from 'zustand';
import { AuthResponse, Role } from '../types';

interface AuthState {
  token: string | null;
  user: {
    id: number;
    email: string;
    nombre: string;
    apellido: string;
    role: Role;
    productorId?: number;
    productorCodigo?: string;
  } | null;
  isAuthenticated: boolean;
  isAdmin: boolean;
  isTecnico: boolean;
  isProductor: boolean;
  login: (authResponse: AuthResponse) => void;
  logout: () => void;
  initialize: () => void;
}

export const useAuthStore = create<AuthState>((set) => ({
  token: null,
  user: null,
  isAuthenticated: false,
  isAdmin: false,
  isTecnico: false,
  isProductor: false,

  login: (authResponse: AuthResponse) => {
    localStorage.setItem('token', authResponse.token);
    localStorage.setItem('user', JSON.stringify({
      id: authResponse.usuarioId,
      email: authResponse.email,
      nombre: authResponse.nombre,
      apellido: authResponse.apellido,
      role: authResponse.role,
      productorId: authResponse.productorId,
      productorCodigo: authResponse.productorCodigo,
    }));

    set({
      token: authResponse.token,
      user: {
        id: authResponse.usuarioId,
        email: authResponse.email,
        nombre: authResponse.nombre,
        apellido: authResponse.apellido,
        role: authResponse.role,
        productorId: authResponse.productorId,
        productorCodigo: authResponse.productorCodigo,
      },
      isAuthenticated: true,
      isAdmin: authResponse.role === 'ADMIN',
      isTecnico: authResponse.role === 'TECNICO',
      isProductor: authResponse.role === 'PRODUCTOR',
    });
  },

  logout: () => {
    localStorage.removeItem('token');
    localStorage.removeItem('user');
    set({
      token: null,
      user: null,
      isAuthenticated: false,
      isAdmin: false,
      isTecnico: false,
      isProductor: false,
    });
  },

  initialize: () => {
    const token = localStorage.getItem('token');
    const userStr = localStorage.getItem('user');

    if (token && userStr) {
      try {
        const user = JSON.parse(userStr);
        set({
          token,
          user,
          isAuthenticated: true,
          isAdmin: user.role === 'ADMIN',
          isTecnico: user.role === 'TECNICO',
          isProductor: user.role === 'PRODUCTOR',
        });
      } catch {
        localStorage.removeItem('token');
        localStorage.removeItem('user');
      }
    }
  },
}));

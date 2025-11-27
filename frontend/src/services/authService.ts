import { api } from '../config/api';
import { LoginRequest, RegisterRequest, LoginResponse } from '../types';

export const authService = {
  login: async (credentials: LoginRequest): Promise<LoginResponse> => {
    const response = await api.post<LoginResponse>('/api/auth/login', credentials);
    return response.data;
  },

  register: async (userData: RegisterRequest): Promise<LoginResponse> => {
    const response = await api.post<LoginResponse>('/api/auth/register', userData);
    return response.data;
  },

  checkEmailExists: async (email: string): Promise<boolean> => {
    const response = await api.get<boolean>(`/api/users/exists/email/${email}`);
    return response.data;
  },

  checkUsernameExists: async (username: string): Promise<boolean> => {
    const response = await api.get<boolean>(`/api/users/exists/username/${username}`);
    return response.data;
  },
};


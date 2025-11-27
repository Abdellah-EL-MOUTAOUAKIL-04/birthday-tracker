import { useMutation, useQueryClient } from '@tanstack/react-query';
import { authService } from '../services/authService';
import { LoginRequest, RegisterRequest } from '../types';
import { useAuthContext } from '../contexts/AuthContext';

export const useLogin = () => {
  const { login } = useAuthContext();
  const queryClient = useQueryClient();

  return useMutation({
    mutationFn: (credentials: LoginRequest) => authService.login(credentials),
    onSuccess: (data) => {
      login(data.token, data.user);
      queryClient.invalidateQueries({ queryKey: ['friends'] });
    },
  });
};

export const useRegister = () => {
  const { login } = useAuthContext();
  const queryClient = useQueryClient();

  return useMutation({
    mutationFn: (userData: RegisterRequest) => authService.register(userData),
    onSuccess: (data) => {
      login(data.token, data.user);
      queryClient.invalidateQueries({ queryKey: ['friends'] });
    },
  });
};


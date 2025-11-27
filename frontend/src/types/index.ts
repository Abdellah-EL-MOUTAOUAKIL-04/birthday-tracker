export interface User {
  id: number;
  username: string;
  email: string;
}

export interface Friend {
  id: number;
  firstName: string;
  lastName: string;
  birthDate: string;
}

export interface LoginRequest {
  emailOrUsername: string;
  password: string;
}

export interface RegisterRequest {
  username: string;
  email: string;
  password: string;
}

export interface CreateFriendRequest {
  firstName: string;
  lastName: string;
  birthDate: string;
}

export interface LoginResponse {
  token: string;
  user: User;
}

export interface AuthContextType {
  user: User | null;
  token: string | null;
  login: (token: string, user: User) => void;
  logout: () => void;
  isAuthenticated: boolean;
}

import { api } from '../config/api';
import { Friend, CreateFriendRequest } from '../types';

export const friendService = {
  getAllFriends: async (): Promise<Friend[]> => {
    const response = await api.get<Friend[]>('/api/friends');
    return response.data;
  },

  getUpcomingBirthdays: async (): Promise<Friend[]> => {
    const response = await api.get<Friend[]>('/api/friends/upcoming-birthdays');
    return response.data;
  },

  createFriend: async (friendData: CreateFriendRequest): Promise<Friend> => {
    const response = await api.post<Friend>('/api/friends', friendData);
    return response.data;
  },

  deleteFriend: async (friendId: number): Promise<void> => {
    await api.delete(`/api/friends/${friendId}`);
  },
};


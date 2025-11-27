import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query';
import toast from 'react-hot-toast';
import { friendService } from '../services/friendService';
import { CreateFriendRequest } from '../types';

export const useFriends = () => {
  return useQuery({
    queryKey: ['friends'],
    queryFn: () => friendService.getAllFriends(),
  });
};

export const useUpcomingBirthdays = () => {
  return useQuery({
    queryKey: ['friends', 'upcoming-birthdays'],
    queryFn: () => friendService.getUpcomingBirthdays(),
  });
};

export const useCreateFriend = () => {
  const queryClient = useQueryClient();

  return useMutation({
    mutationFn: (friendData: CreateFriendRequest) => friendService.createFriend(friendData),
    onSuccess: (data) => {
      queryClient.invalidateQueries({ queryKey: ['friends'] });
      toast.success(`${data.firstName} ${data.lastName} a été ajouté avec succès !`);
    },
    onError: (error: any) => {
      toast.error(error.response?.data?.message || 'Erreur lors de l\'ajout de l\'ami');
    },
  });
};

export const useDeleteFriend = () => {
  const queryClient = useQueryClient();

  return useMutation({
    mutationFn: (friendId: number) => friendService.deleteFriend(friendId),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['friends'] });
      toast.success('Ami supprimé avec succès');
    },
    onError: (error: any) => {
      toast.error(error.response?.data?.message || 'Erreur lors de la suppression de l\'ami');
    },
  });
};


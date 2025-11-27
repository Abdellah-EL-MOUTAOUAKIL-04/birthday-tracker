import { Friend } from '../types';
import { FriendListItem } from './FriendListItem';

interface FriendsListProps {
  friends: Friend[];
  onDelete: (id: number) => void;
  isDeleting?: boolean;
  isLoading?: boolean;
}

export const FriendsList = ({ friends, onDelete, isDeleting, isLoading }: FriendsListProps) => {
  if (isLoading) {
    return (
      <div className="text-center py-12">
        <div className="inline-block animate-spin rounded-full h-8 w-8 border-b-2 border-gray-600"></div>
      </div>
    );
  }

  if (friends.length === 0) {
    return null;
  }

  return (
    <div className="card p-0 overflow-hidden">
      {friends.map((friend) => (
        <FriendListItem
          key={friend.id}
          friend={friend}
          onDelete={onDelete}
          isDeleting={isDeleting}
        />
      ))}
    </div>
  );
};


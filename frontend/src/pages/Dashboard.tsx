import { useState } from 'react';
import { useFriends, useUpcomingBirthdays, useDeleteFriend } from '../hooks/useFriends';
import { useAuthContext } from '../contexts/AuthContext';
import { AddFriendModal } from '../components/AddFriendModal';
import { DashboardHeader } from '../components/DashboardHeader';
import { StatsCards } from '../components/StatsCards';
import { AddFriendButton } from '../components/AddFriendButton';
import { SectionHeader } from '../components/SectionHeader';
import { FriendsList } from '../components/FriendsList';
import { EmptyState } from '../components/EmptyState';

export const Dashboard = () => {
  const { user, logout } = useAuthContext();
  const [showAddModal, setShowAddModal] = useState(false);
  const { data: friends = [], isLoading: friendsLoading } = useFriends();
  const { data: upcomingBirthdays = [], isLoading: birthdaysLoading } = useUpcomingBirthdays();
  const deleteFriendMutation = useDeleteFriend();

  const handleDelete = async (friendId: number) => {
    const friend = friends.find(f => f.id === friendId) || upcomingBirthdays.find(f => f.id === friendId);
    const name = friend ? `${friend.firstName} ${friend.lastName}` : 'cet ami';
    
    if (window.confirm(`Êtes-vous sûr de vouloir supprimer ${name} ?`)) {
      try {
        await deleteFriendMutation.mutateAsync(friendId);
        // Le toast de succès est géré par le hook
      } catch (error) {
        // Le toast d'erreur est géré par le hook
      }
    }
  };

  const todayBirthdays = upcomingBirthdays.filter((f) => {
    const today = new Date();
    const birth = new Date(f.birthDate);
    const thisYear = new Date(today.getFullYear(), birth.getMonth(), birth.getDate());
    return thisYear.toDateString() === today.toDateString();
  });

  return (
    <div className="min-h-screen px-4 py-8 md:px-8 lg:px-12 bg-gray-50 dark:bg-gray-900">
      <div className="max-w-4xl mx-auto">
        <DashboardHeader username={user?.username || ''} onLogout={logout} />

        <StatsCards
          totalFriends={friends.length}
          upcomingBirthdays={upcomingBirthdays.length}
          todayBirthdays={todayBirthdays.length}
        />

        <AddFriendButton onClick={() => setShowAddModal(true)} />

        {upcomingBirthdays.length > 0 && (
          <section className="mb-12">
            <SectionHeader title="Prochains anniversaires" />
            <FriendsList
              friends={upcomingBirthdays}
              onDelete={handleDelete}
              isDeleting={deleteFriendMutation.isPending}
              isLoading={birthdaysLoading}
            />
          </section>
        )}

        <section>
          <SectionHeader title="Tous mes amis" />
          {friendsLoading ? (
            <div className="text-center py-12">
              <div className="inline-block animate-spin rounded-full h-8 w-8 border-b-2 border-gray-600"></div>
            </div>
          ) : friends.length === 0 ? (
            <EmptyState onAddFriend={() => setShowAddModal(true)} />
          ) : (
            <FriendsList
              friends={friends}
              onDelete={handleDelete}
              isDeleting={deleteFriendMutation.isPending}
              isLoading={false}
            />
          )}
        </section>
      </div>

      <AddFriendModal isOpen={showAddModal} onClose={() => setShowAddModal(false)} />
    </div>
  );
};

import { Friend } from '../types';
import { formatDate, getDaysUntilBirthday, getAge } from '../utils/dateUtils';

interface FriendCardProps {
  friend: Friend;
  onDelete: (id: number) => void;
  isDeleting?: boolean;
}

export const FriendCard = ({ friend, onDelete, isDeleting }: FriendCardProps) => {
  const daysUntil = getDaysUntilBirthday(friend.birthDate);
  const age = getAge(friend.birthDate);
  const nextAge = age + 1;

  return (
    <div className="card hover:scale-105 transition-transform duration-300 animate-slide-up">
      <div className="flex items-start justify-between mb-4">
        <div className="flex-1">
          <h3 className="text-xl font-bold text-gray-900 dark:text-white mb-1">
            {friend.firstName} {friend.lastName}
          </h3>
          <p className="text-sm text-gray-600 dark:text-gray-400">
            Né(e) le {formatDate(friend.birthDate)}
          </p>
          <p className="text-sm text-gray-500 dark:text-gray-500 mt-1">
            {age} ans • {nextAge} ans dans {daysUntil} jour{daysUntil !== 1 ? 's' : ''}
          </p>
        </div>
        <button
          onClick={() => onDelete(friend.id)}
          disabled={isDeleting}
          className="ml-4 text-red-500 hover:text-red-700 dark:hover:text-red-400 transition-colors disabled:opacity-50"
          title="Supprimer"
        >
          <svg className="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16" />
          </svg>
        </button>
      </div>

      <div className="mt-4 pt-4 border-t border-gray-200 dark:border-gray-700">
        <div className="flex items-center justify-between">
          <span className="text-xs font-medium text-gray-500 dark:text-gray-400">Prochain anniversaire</span>
          <span className={`text-sm font-bold ${
            daysUntil === 0 
              ? 'text-red-600 dark:text-red-400' 
              : daysUntil <= 7 
              ? 'text-orange-600 dark:text-orange-400' 
              : 'text-purple-600 dark:text-purple-400'
          }`}>
            {daysUntil === 0 ? "🎉 Aujourd'hui!" : `${daysUntil} jour${daysUntil !== 1 ? 's' : ''}`}
          </span>
        </div>
      </div>
    </div>
  );
};


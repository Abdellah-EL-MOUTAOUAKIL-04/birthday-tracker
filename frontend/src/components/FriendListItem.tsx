import { Friend } from '../types';
import { formatDate, getDaysUntilBirthday, getAge } from '../utils/dateUtils';

interface FriendListItemProps {
  friend: Friend;
  onDelete: (id: number) => void;
  isDeleting?: boolean;
}

export const FriendListItem = ({ friend, onDelete, isDeleting }: FriendListItemProps) => {
  const daysUntil = getDaysUntilBirthday(friend.birthDate);
  const age = getAge(friend.birthDate);
  const nextAge = age + 1;

  return (
    <div className="flex items-center justify-between p-4 border-b border-gray-200 dark:border-gray-700 last:border-b-0 hover:bg-gray-50 dark:hover:bg-gray-800 transition-colors">
      <div className="flex-1">
        <div className="flex items-center gap-3">
          <div className="flex-shrink-0 w-12 h-12 rounded-full bg-gray-100 dark:bg-gray-700 flex items-center justify-center border border-gray-200 dark:border-gray-600">
            <span className="text-sm text-gray-700 dark:text-gray-300 font-semibold">
              {friend.firstName[0]}{friend.lastName[0]}
            </span>
          </div>
          <div className="flex-1 min-w-0">
            <h3 className="text-base font-semibold text-gray-900 dark:text-white truncate mb-1">
              {friend.firstName} {friend.lastName}
            </h3>
            <p className="text-sm text-gray-500 dark:text-gray-400">
              Né(e) le {formatDate(friend.birthDate)} • {age} ans
            </p>
          </div>
        </div>
      </div>
      
      <div className="flex items-center gap-4 ml-4">
        <div className="text-right min-w-[100px]">
          <div className={`text-sm font-medium mb-1 ${
            daysUntil === 0 
              ? 'text-red-600 dark:text-red-400' 
              : daysUntil <= 7 
              ? 'text-orange-600 dark:text-orange-400' 
              : 'text-gray-900 dark:text-white'
          }`}>
            {daysUntil === 0 ? "Aujourd'hui" : `Dans ${daysUntil} jour${daysUntil !== 1 ? 's' : ''}`}
          </div>
          <div className="text-xs text-gray-500 dark:text-gray-400">
            {nextAge} ans
          </div>
        </div>
        <button
          onClick={() => onDelete(friend.id)}
          disabled={isDeleting}
          className="text-gray-400 hover:text-red-600 dark:hover:text-red-400 transition-colors disabled:opacity-50 p-2 hover:bg-red-50 dark:hover:bg-red-900/20 rounded-lg"
          title="Supprimer"
        >
          <svg className="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16" />
          </svg>
        </button>
      </div>
    </div>
  );
};


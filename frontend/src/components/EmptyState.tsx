interface EmptyStateProps {
  onAddFriend: () => void;
}

export const EmptyState = ({ onAddFriend }: EmptyStateProps) => {
  return (
    <div className="card text-center py-12">
      <div className="text-5xl mb-4">🎈</div>
      <h3 className="text-lg font-semibold text-gray-900 dark:text-white mb-2">
        Aucun ami enregistré
      </h3>
      <p className="text-gray-600 dark:text-gray-400 mb-6">
        Commencez par ajouter votre premier ami !
      </p>
      <button
        onClick={onAddFriend}
        className="btn-primary"
      >
        <svg className="w-5 h-5 inline mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M12 4v16m8-8H4" />
        </svg>
        Ajouter un ami
      </button>
    </div>
  );
};


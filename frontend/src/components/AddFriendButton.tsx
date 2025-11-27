interface AddFriendButtonProps {
  onClick: () => void;
}

export const AddFriendButton = ({ onClick }: AddFriendButtonProps) => {
  return (
    <div className="mb-6">
      <button
        onClick={onClick}
        className="btn-primary flex items-center gap-2"
      >
        <svg className="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M12 4v16m8-8H4" />
        </svg>
        Ajouter un ami
      </button>
    </div>
  );
};


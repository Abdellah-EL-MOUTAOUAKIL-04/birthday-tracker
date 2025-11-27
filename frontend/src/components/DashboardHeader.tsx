interface DashboardHeaderProps {
  username: string;
  onLogout: () => void;
}

export const DashboardHeader = ({ username, onLogout }: DashboardHeaderProps) => {
  return (
    <header className="mb-8">
      <div className="flex flex-col md:flex-row md:items-center md:justify-between gap-4">
        <div>
          <h1 className="text-3xl md:text-4xl font-bold text-gray-900 dark:text-white mb-2">
            Birthday Tracker
          </h1>
          <p className="text-gray-600 dark:text-gray-400">
            Bonjour, <span className="font-semibold text-gray-900 dark:text-white">{username}</span>
          </p>
        </div>
        <button
          onClick={onLogout}
          className="btn-secondary self-start md:self-auto flex items-center gap-2"
        >
          <svg className="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M17 16l4-4m0 0l-4-4m4 4H7m6 4v1a3 3 0 01-3 3H6a3 3 0 01-3-3V7a3 3 0 013-3h4a3 3 0 013 3v1" />
          </svg>
          Déconnexion
        </button>
      </div>
    </header>
  );
};


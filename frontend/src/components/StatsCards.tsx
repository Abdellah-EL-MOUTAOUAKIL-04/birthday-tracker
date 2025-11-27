interface StatsCardsProps {
  totalFriends: number;
  upcomingBirthdays: number;
  todayBirthdays: number;
}

export const StatsCards = ({ totalFriends, upcomingBirthdays, todayBirthdays }: StatsCardsProps) => {
  return (
    <div className="grid grid-cols-1 md:grid-cols-3 gap-4 mb-8">
      <div className="card">
        <div className="flex items-center gap-3">
          <div className="w-12 h-12 rounded-lg bg-gray-100 dark:bg-gray-700 flex items-center justify-center">
            <svg className="w-6 h-6 text-gray-600 dark:text-gray-300" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M17 20h5v-2a3 3 0 00-5.356-1.857M17 20H7m10 0v-2c0-.656-.126-1.283-.356-1.857M7 20H2v-2a3 3 0 015.356-1.857M7 20v-2c0-.656.126-1.283.356-1.857m0 0a5.002 5.002 0 019.288 0M15 7a3 3 0 11-6 0 3 3 0 016 0zm6 3a2 2 0 11-4 0 2 2 0 014 0zM7 10a2 2 0 11-4 0 2 2 0 014 0z" />
            </svg>
          </div>
          <div>
            <div className="text-2xl font-bold text-gray-900 dark:text-white">{totalFriends}</div>
            <div className="text-sm text-gray-600 dark:text-gray-400">Ami{totalFriends !== 1 ? 's' : ''} enregistré{totalFriends !== 1 ? 's' : ''}</div>
          </div>
        </div>
      </div>
      
      <div className="card">
        <div className="flex items-center gap-3">
          <div className="w-12 h-12 rounded-lg bg-gray-100 dark:bg-gray-700 flex items-center justify-center">
            <svg className="w-6 h-6 text-gray-600 dark:text-gray-300" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M8 7V3m8 4V3m-9 8h10M5 21h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z" />
            </svg>
          </div>
          <div>
            <div className="text-2xl font-bold text-gray-900 dark:text-white">{upcomingBirthdays}</div>
            <div className="text-sm text-gray-600 dark:text-gray-400">Prochain{upcomingBirthdays !== 1 ? 's' : ''} anniversaire{upcomingBirthdays !== 1 ? 's' : ''}</div>
          </div>
        </div>
      </div>
      
      <div className="card">
        <div className="flex items-center gap-3">
          <div className="w-12 h-12 rounded-lg bg-gray-100 dark:bg-gray-700 flex items-center justify-center">
            <svg className="w-6 h-6 text-gray-600 dark:text-gray-300" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
            </svg>
          </div>
          <div>
            <div className="text-2xl font-bold text-gray-900 dark:text-white">{todayBirthdays}</div>
            <div className="text-sm text-gray-600 dark:text-gray-400">Anniversaire{todayBirthdays !== 1 ? 's' : ''} aujourd'hui</div>
          </div>
        </div>
      </div>
    </div>
  );
};


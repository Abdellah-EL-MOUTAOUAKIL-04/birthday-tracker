# Architecture du Frontend

## 📁 Structure des dossiers

```
frontend/
├── src/
│   ├── components/          # Composants réutilisables
│   │   ├── AddFriendModal.tsx
│   │   ├── FriendCard.tsx
│   │   └── ProtectedRoute.tsx
│   ├── config/              # Configuration
│   │   └── api.ts           # Configuration Axios avec intercepteurs
│   ├── contexts/            # Contextes React
│   │   └── AuthContext.tsx  # Gestion de l'authentification
│   ├── hooks/               # Custom hooks
│   │   ├── useAuth.ts       # Hooks pour l'authentification
│   │   └── useFriends.ts    # Hooks pour les amis (React Query)
│   ├── pages/               # Pages de l'application
│   │   ├── Dashboard.tsx    # Page principale
│   │   ├── Login.tsx        # Page de connexion
│   │   └── Register.tsx     # Page d'inscription
│   ├── services/            # Services API
│   │   ├── authService.ts   # Service d'authentification
│   │   └── friendService.ts # Service des amis
│   ├── types/               # Types TypeScript
│   │   └── index.ts
│   ├── utils/               # Utilitaires
│   │   └── dateUtils.ts     # Fonctions de manipulation de dates
│   ├── App.tsx              # Composant principal avec routing
│   ├── main.tsx             # Point d'entrée
│   └── index.css            # Styles Tailwind
├── .env.example             # Exemple de configuration
├── package.json
├── tailwind.config.js
├── postcss.config.js
└── vite.config.ts
```

## 🏗️ Architecture

### Séparation des responsabilités

1. **Services** (`services/`)
   - Communication avec l'API backend
   - Utilisation d'Axios configuré
   - Pas de logique métier

2. **Hooks** (`hooks/`)
   - Encapsulation de la logique React Query
   - Gestion du cache et des mutations
   - Interface simple pour les composants

3. **Contextes** (`contexts/`)
   - Gestion de l'état global (authentification)
   - Persistance dans localStorage

4. **Composants** (`components/`)
   - Composants réutilisables
   - Logique de présentation uniquement

5. **Pages** (`pages/`)
   - Composition de composants
   - Gestion de l'état local
   - Appels aux hooks

## 🔐 Authentification

- **JWT Token** stocké dans localStorage
- **Intercepteur Axios** ajoute automatiquement le token aux requêtes
- **Protected Routes** redirigent vers /login si non authentifié
- **Public Routes** redirigent vers / si déjà authentifié

## 📡 Gestion des données

- **React Query** pour le cache et la synchronisation
- **Optimistic updates** pour une meilleure UX
- **Invalidation automatique** après mutations
- **Retry logic** configuré

## 🎨 Styling

- **Tailwind CSS** pour le styling
- **Design system** avec classes utilitaires personnalisées
- **Responsive design** mobile-first
- **Dark mode** supporté
- **Animations** fluides

## ✅ Bonnes pratiques implémentées

1. **TypeScript** pour la sécurité des types
2. **Separation of Concerns** - architecture modulaire
3. **DRY** - pas de duplication de code
4. **Error Handling** - gestion d'erreurs centralisée
5. **Loading States** - indicateurs de chargement
6. **Form Validation** - validation côté client
7. **Accessibility** - labels et structure sémantique
8. **Performance** - lazy loading, code splitting
9. **Clean Code** - noms explicites, fonctions pures
10. **Security** - tokens sécurisés, validation des inputs


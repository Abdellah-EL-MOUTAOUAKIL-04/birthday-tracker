# Birthday Tracker - Frontend

Application React moderne pour gérer les anniversaires de vos amis.

## 🚀 Technologies

- **React 19** avec TypeScript
- **Vite** - Build tool ultra-rapide
- **React Query** - Gestion des données serveur
- **Axios** - Client HTTP
- **React Router** - Navigation
- **Tailwind CSS** - Styling moderne et responsive
- **date-fns** - Manipulation des dates

## 📦 Installation

```bash
npm install
```

## 🔧 Configuration

Créez un fichier `.env` à la racine du projet frontend :

```env
VITE_API_BASE_URL=http://localhost:8089
```

## 🏃 Démarrage

```bash
npm run dev
```

L'application sera accessible sur `http://localhost:5173`

## 🏗️ Architecture

```
src/
├── components/       # Composants réutilisables
├── contexts/         # Contextes React (Auth)
├── hooks/            # Custom hooks (React Query)
├── pages/            # Pages de l'application
├── services/         # Services API
├── types/            # Types TypeScript
├── utils/            # Utilitaires
└── config/           # Configuration (Axios)
```

## ✨ Fonctionnalités

- ✅ Authentification (Login/Register)
- ✅ Gestion des amis (CRUD)
- ✅ Liste des prochains anniversaires
- ✅ Interface responsive (mobile + desktop)
- ✅ UI moderne inspirée de Dribbble
- ✅ Validation des formulaires
- ✅ Gestion d'erreurs

## 🎨 Design

L'interface utilise un design moderne avec :
- Dégradés de couleurs (purple, pink, orange)
- Animations fluides
- Cards avec ombres
- Mode sombre supporté
- Responsive design

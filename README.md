# Birthday Tracker

Application web complète pour gérer et suivre les anniversaires de vos amis. Cette application permet aux utilisateurs d'enregistrer leurs amis avec leurs dates de naissance et de consulter les prochains anniversaires par ordre chronologique.

## Table des matières

- [Aperçu](#aperçu)
- [Technologies utilisées](#technologies-utilisées)
- [Prérequis](#prérequis)
- [Installation et configuration](#installation-et-configuration)
  - [Backend](#backend)
  - [Frontend](#frontend)
- [Démarrage de l'application](#démarrage-de-lapplication)
- [URLs importantes](#urls-importantes)
- [Fonctionnalités](#fonctionnalités)
- [Architecture](#architecture)
- [Captures d'écran](#captures-décran)
- [API Documentation](#api-documentation)
- [Sécurité](#sécurité)
- [Tests](#tests)
- [Auteur](#auteur)

## Aperçu

Birthday Tracker est une application responsive (mobile + desktop) qui permet de :
- S'authentifier de manière sécurisée
- Enregistrer les informations de vos amis (nom, prénom, date de naissance)
- Consulter la liste de vos amis
- Visualiser les prochains anniversaires triés par ordre chronologique
- Gérer vos amis (ajout, suppression)

## Technologies utilisées

### Backend
- **Java 21** - Langage de programmation
- **Quarkus 3.30.1** - Framework Java moderne
- **Hibernate ORM avec Panache** - ORM pour la gestion de la base de données
- **H2 Database** - Base de données en mémoire
- **JWT (JSON Web Token)** - Authentification sécurisée
- **SmallRye OpenAPI** - Documentation API avec Swagger UI
- **Maven** - Gestionnaire de dépendances
- **MapStruct** - Mapping entre entités et DTOs

### Frontend
- **React 19** - Bibliothèque JavaScript
- **TypeScript** - Typage statique
- **Vite** - Build tool ultra-rapide
- **React Query** - Gestion des données serveur
- **Axios** - Client HTTP
- **React Router DOM** - Navigation
- **Tailwind CSS 3** - Framework CSS utilitaire
- **React Hot Toast** - Notifications toast
- **date-fns** - Manipulation des dates

## Prérequis

Avant de commencer, assurez-vous d'avoir installé :

- **Java 21** ou supérieur ([Télécharger Java](https://www.oracle.com/java/technologies/downloads/))
- **Maven 3.8+** ([Télécharger Maven](https://maven.apache.org/download.cgi))
- **Node.js 18+** et **npm** ([Télécharger Node.js](https://nodejs.org/))

Vérifiez vos installations :

```bash
java -version
mvn -version
node -v
npm -v
```

## Installation et configuration

### Backend

1. **Naviguer vers le dossier backend**

```bash
cd backend
```

2. **Installer les dépendances Maven**

Les dépendances seront automatiquement téléchargées lors de la première exécution. Vous pouvez également exécuter :

```bash
./mvnw clean install
```

3. **Configuration**

Le fichier de configuration se trouve dans `src/main/resources/application.properties`. Les paramètres par défaut sont :

- **Port HTTP** : `8089`
- **Base de données** : H2 en mémoire
- **JWT** : Configuration avec clés publiques/privées
- **CORS** : Activé pour toutes les origines

Aucune configuration supplémentaire n'est nécessaire pour le développement.

### Frontend

1. **Naviguer vers le dossier frontend**

```bash
cd frontend
```

2. **Installer les dépendances npm**

```bash
npm install
```

3. **Configuration**

Créez un fichier `.env` à la racine du dossier `frontend` :

```env
VITE_API_BASE_URL=http://localhost:8089
```

> **Note** : Si votre backend tourne sur un autre port, modifiez cette URL en conséquence.

## Comptes utilisateurs par défaut

L'application crée automatiquement des comptes utilisateurs de test lors du premier démarrage. Vous pouvez utiliser ces comptes pour vous connecter :

| Username | Email | Mot de passe |
|----------|-------|--------------|
| `abdellah` | abdellah@example.com | password123 |
| `bob` | bob@example.com | password123 |
| `charlie` | charlie@example.com | password123 |
| `alice` | alice@example.com | password123 |
| `david` | david@example.com | password123 |

> **Note** : Tous ces comptes ont le même mot de passe : `password123`. Ces comptes sont créés automatiquement avec des données de démonstration (amis et anniversaires) lors de l'initialisation de la base de données.

## Démarrage de l'application

### Option 1 : Avec Docker Compose (Recommandé)

La méthode la plus simple pour démarrer l'application complète :

```bash
# À la racine du projet
docker-compose up --build
```

Cette commande va :
- Construire les images Docker pour le backend et le frontend
- Démarrer les deux services
- Le backend sera accessible sur http://localhost:8089
- Le frontend sera accessible sur http://localhost:80

Pour arrêter les services :

```bash
docker-compose down
```

Pour reconstruire les images après des modifications :

```bash
docker-compose up --build
```

### Option 2 : Démarrage manuel

#### Démarrer le Backend

Dans le dossier `backend`, exécutez :

```bash
# Sur Windows
.\mvnw quarkus:dev

# Sur Linux/Mac
./mvnw quarkus:dev
```

Le serveur backend démarrera sur le port **8089**. Vous verrez dans la console :

```
Listening on: http://localhost:8089
```

#### Démarrer le Frontend

Dans un nouveau terminal, naviguez vers le dossier `frontend` et exécutez :

```bash
npm run dev
```

Le serveur de développement frontend démarrera sur le port **5173** (par défaut). Vous verrez :

```
➜  Local:   http://localhost:5173/
```

## URLs importantes

Une fois les deux serveurs démarrés, vous pouvez accéder à :

| Service | URL | Description |
|---------|-----|-------------|
| **Application Frontend** | http://localhost:80 (Docker) ou http://localhost:5173 (Dev) | Interface utilisateur de l'application |
| **API Backend** | http://localhost:8089 | API REST du backend |
| **Swagger UI** | http://localhost:8089/swagger-ui | Documentation interactive de l'API |
| **OpenAPI JSON** | http://localhost:8089/openapi | Spécification OpenAPI au format JSON |
| **Quarkus Dev UI** | http://localhost:8089/q/dev | Interface de développement Quarkus |

## Fonctionnalités

### Authentification
- Inscription de nouveaux utilisateurs
- Connexion avec email/username et mot de passe
- Authentification JWT sécurisée
- Gestion de session avec localStorage
- Protection des routes

### Gestion des amis
- Ajout d'un ami (prénom, nom, date de naissance)
- Liste de tous les amis
- Suppression d'un ami
- Validation des données côté client et serveur

### Anniversaires
- Affichage des prochains anniversaires triés chronologiquement
- Calcul automatique de l'âge
- Indication du nombre de jours jusqu'au prochain anniversaire
- Statistiques (total d'amis, prochains anniversaires, anniversaires aujourd'hui)

### Interface utilisateur
- Design responsive (mobile + desktop)
- Interface moderne et épurée
- Notifications toast pour les actions
- Gestion des états de chargement
- Gestion des erreurs

## Architecture

### Backend

```
backend/
├── src/main/java/ma/abdellah_el_moutaouakil/
│   ├── config/          # Configuration (DataInitializer, OpenApiConfig)
│   ├── dto/             # Data Transfer Objects (Request/Response)
│   ├── entities/        # Entités JPA (User, Friend)
│   ├── exception/       # Gestion des exceptions
│   ├── mapper/          # MapStruct mappers
│   ├── repository/       # Repositories Panache
│   ├── resource/        # Contrôleurs REST (AuthResource, FriendResource, UserResource)
│   ├── security/        # Configuration sécurité JWT
│   └── service/         # Logique métier
└── src/main/resources/
    ├── application.properties  # Configuration
    └── import.sql              # Script SQL initial
```

### Frontend

```
frontend/
├── src/
│   ├── components/      # Composants réutilisables
│   ├── config/          # Configuration (Axios)
│   ├── contexts/        # Contextes React (AuthContext)
│   ├── hooks/           # Custom hooks (React Query)
│   ├── pages/           # Pages de l'application
│   ├── services/        # Services API
│   ├── types/           # Types TypeScript
│   └── utils/           # Utilitaires
```

## Captures d'écran

### Page de connexion
<!-- Ajoutez ici une capture d'écran de la page de connexion -->
![Page de connexion](./docs/images/login.png)

### Page d'inscription
<!-- Ajoutez ici une capture d'écran de la page d'inscription -->
![Page d'inscription](./docs/images/register.png)

### Dashboard principal
<!-- Ajoutez ici une capture d'écran du dashboard -->
![Dashboard](./docs/images/dashboard.png)

> **Note** : Créez un dossier `docs/images/` à la racine du projet et ajoutez vos captures d'écran avec les noms indiqués ci-dessus.

## API Documentation

### Accès à Swagger UI

Une fois le backend démarré, accédez à la documentation interactive de l'API :

**URL** : http://localhost:8089/swagger-ui

### Endpoints principaux

#### Authentification

| Méthode | Endpoint | Description | Authentification |
|---------|----------|-------------|------------------|
| POST | `/api/auth/register` | Créer un nouveau compte | Non |
| POST | `/api/auth/login` | Se connecter | Non |

#### Amis

| Méthode | Endpoint | Description | Authentification |
|---------|----------|-------------|------------------|
| GET | `/api/friends` | Liste de tous les amis | Oui (JWT) |
| GET | `/api/friends/upcoming-birthdays` | Prochains anniversaires | Oui (JWT) |
| POST | `/api/friends` | Ajouter un ami | Oui (JWT) |
| DELETE | `/api/friends/{id}` | Supprimer un ami | Oui (JWT) |

#### Utilisateurs

| Méthode | Endpoint | Description | Authentification |
|---------|----------|-------------|------------------|
| GET | `/api/users/{id}` | Récupérer un utilisateur | Oui (JWT) |
| GET | `/api/users/username/{username}` | Récupérer par username | Oui (JWT) |
| GET | `/api/users/exists/email/{email}` | Vérifier si email existe | Non |
| GET | `/api/users/exists/username/{username}` | Vérifier si username existe | Non |

### Exemple de requête

**Connexion** :
```bash
curl -X POST http://localhost:8089/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "emailOrUsername": "user@example.com",
    "password": "password123"
  }'
```

**Ajouter un ami** (avec token JWT) :
```bash
curl -X POST http://localhost:8089/api/friends \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{
    "firstName": "Jean",
    "lastName": "Dupont",
    "birthDate": "1990-05-15"
  }'
```

## Sécurité

- **Authentification JWT** : Tous les endpoints protégés nécessitent un token JWT valide
- **Validation des données** : Validation côté client et serveur
- **CORS** : Configuration CORS pour permettre les requêtes depuis le frontend
- **Hachage des mots de passe** : Les mots de passe sont hachés avant stockage
- **Isolation des données** : Chaque utilisateur ne peut accéder qu'à ses propres amis

## Tests

### Backend

Exécuter les tests unitaires et d'intégration :

```bash
cd backend
./mvnw test
```

### Frontend

Exécuter les tests (si configurés) :

```bash
cd frontend
npm test
```

## Docker

### Build des images individuellement

**Backend** :
```bash
cd backend
docker build -t birthday-tracker-backend .
docker run -p 8089:8089 birthday-tracker-backend
```

**Frontend** :
```bash
cd frontend
docker build -t birthday-tracker-frontend .
docker run -p 80:80 birthday-tracker-frontend
```

### Docker Compose

Le fichier `docker-compose.yml` à la racine du projet permet de démarrer l'ensemble de l'application :

```bash
# Démarrer les services
docker-compose up

# Démarrer en arrière-plan
docker-compose up -d

# Arrêter les services
docker-compose down

# Voir les logs
docker-compose logs -f

# Reconstruire les images
docker-compose build --no-cache
```

### Avantages des Dockerfiles multi-stage

- **Build optimisé** : Les dépendances sont téléchargées dans une étape séparée, permettant une meilleure mise en cache
- **Images légères** : Seuls les fichiers nécessaires sont copiés dans l'image finale
- **Sécurité** : L'image de production ne contient pas les outils de build
- **Performance** : Builds plus rapides grâce à la mise en cache des couches Docker

## Scripts disponibles

### Backend

```bash
# Mode développement
./mvnw quarkus:dev

# Compiler le projet
./mvnw clean compile

# Exécuter les tests
./mvnw test

# Créer un package
./mvnw package
```

### Frontend

```bash
# Mode développement
npm run dev

# Build de production
npm run build

# Prévisualiser le build
npm run preview

# Linter
npm run lint
```

## Dépannage

### Le backend ne démarre pas

- Vérifiez que le port 8089 n'est pas déjà utilisé
- Assurez-vous que Java 21 est installé et configuré
- Vérifiez les logs dans la console

### Le frontend ne peut pas se connecter au backend

- Vérifiez que le backend est bien démarré sur le port 8089
- Vérifiez le fichier `.env` dans le dossier frontend
- Vérifiez la configuration CORS dans `application.properties`
- Si vous utilisez Docker, vérifiez que les deux services sont sur le même réseau

### Problèmes avec Docker

- **Port déjà utilisé** : Vérifiez que les ports 80 et 8089 ne sont pas déjà utilisés
- **Build échoue** : Essayez `docker-compose build --no-cache` pour reconstruire sans cache
- **Conteneur ne démarre pas** : Vérifiez les logs avec `docker-compose logs`
- **Frontend ne se connecte pas au backend** : Assurez-vous que le backend est démarré avant le frontend (utilisez `depends_on` dans docker-compose)
- **Variables d'environnement** : Pour le frontend, la variable `VITE_API_BASE_URL` doit être définie au moment du build, pas au runtime

### Erreurs d'authentification

- Vérifiez que les clés JWT (publicKey.pem et privateKey.pem) sont présentes
- Vérifiez la configuration JWT dans `application.properties`

## Auteur

**Abdellah EL MOUTAOUAKIL**
# Harmonia Backend

Ce projet est le backend de l'application Harmonia, une plateforme de gestion du stress et de bien-être.

## Structure du projet

Le projet suit une architecture en couches standard pour les applications Spring Boot :

```
harmonia-backend/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── harmonia/
│   │   │           ├── config/         # Classes de configuration
│   │   │           ├── controller/     # Contrôleurs REST
│   │   │           ├── dto/            # Objets de transfert de données
│   │   │           ├── entity/         # Entités JPA
│   │   │           ├── exception/      # Gestionnaires d'exceptions
│   │   │           ├── repository/     # Repositories JPA
│   │   │           ├── security/       # Configuration de sécurité
│   │   │           ├── service/        # Services métier
│   │   │           └── HarmoniaApplication.java  # Point d'entrée
│   │   └── resources/
│   │       └── application.properties  # Configuration
│   └── test/
│       └── java/
│           └── com/
│               └── harmonia/
│                   └── ...             # Tests unitaires et d'intégration
└── pom.xml                             # Dépendances Maven
```

## Fonctionnalités

- Authentification et autorisation avec JWT
- Gestion des utilisateurs
- Tests de stress
- Messages de contact

## Prérequis

- Java 17
- Maven
- MySQL

## Configuration

La configuration de la base de données et d'autres paramètres se trouve dans `src/main/resources/application.properties`.

## Démarrage

Pour démarrer l'application, exécutez la commande suivante à la racine du projet :

```bash
mvn spring-boot:run
```

L'application sera accessible à l'adresse http://localhost:8080.

## API REST

- `/api/auth` - Authentification
- `/api/users` - Gestion des utilisateurs
- `/api/contact` - Messages de contact
- `/api/stress-tests` - Tests de stress 
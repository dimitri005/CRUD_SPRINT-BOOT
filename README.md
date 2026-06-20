# CRUD Spring Boot — Gestion des Exceptions

API REST CRUD complète développée en Java avec Spring Boot, incluant une gestion structurée des exceptions métier et techniques.

## Contexte

Ce projet implémente les opérations de base (Create, Read, Update, Delete) sur une entité métier exposée via une API REST, avec un mécanisme robuste de gestion des erreurs — réponses HTTP cohérentes, messages d'erreur structurés, et séparation claire des couches.

## Fonctionnalités

- **CRUD complet** : endpoints REST pour créer, lire, modifier et supprimer des ressources
- **Gestion des exceptions** : handler global via `@ControllerAdvice` / `@ExceptionHandler`
- **Réponses HTTP normalisées** : codes de statut adaptés (400, 404, 409, 500)
- **Validation des données** : contraintes Bean Validation (`@NotNull`, `@NotBlank`, etc.)
- **Architecture en couches** : Controller → Service → Repository (Spring Data JPA)

## Stack technique

- **Langage** : Java
- **Framework** : Spring Boot
- **Persistance** : Spring Data JPA / Hibernate
- **Build** : Maven
- **Base de données** : configurable (H2 en développement)

## Structure du projet

```
src/
├── main/
│   ├── java/
│   │   └── ...
│   │       ├── controller/     # Endpoints REST
│   │       ├── service/        # Logique métier
│   │       ├── repository/     # Accès données (JPA)
│   │       ├── model/          # Entités JPA
│   │       ├── dto/            # Objets de transfert
│   │       └── exception/      # Exceptions custom + handler global
│   └── resources/
│       └── application.properties
└── test/
    └── java/                   # Tests unitaires et d'intégration
```

## Lancement

```bash
# Cloner le projet
git clone https://github.com/dimitri005/CRUD_SPRINT-BOOT.git
cd CRUD_SPRINT-BOOT

# Lancer avec Maven
./mvnw spring-boot:run
```

L'API sera disponible sur `http://localhost:8080`.

## Endpoints principaux

| Méthode | Endpoint        | Description              |
|---------|-----------------|--------------------------|
| GET     | `/api/items`    | Lister toutes les ressources |
| GET     | `/api/items/{id}` | Récupérer par ID        |
| POST    | `/api/items`    | Créer une ressource      |
| PUT     | `/api/items/{id}` | Modifier une ressource  |
| DELETE  | `/api/items/{id}` | Supprimer une ressource |

## Gestion des erreurs

Les erreurs sont retournées sous un format JSON uniforme :

```json
{
  "status": 404,
  "message": "Ressource introuvable avec l'id : 5",
  "timestamp": "2026-06-20T10:30:00"
}
```

## Auteur

**Jimmy Kenmo** — Data Science & Business Intelligence  
Université de Dschang — Licence Professionnelle SIAD  
[Portfolio](https://portfolio-data-kenmo.netlify.app)

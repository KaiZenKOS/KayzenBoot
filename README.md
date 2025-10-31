# API de Gestion des Joueurs des Lakers

Yo ! Bienvenue dans ce tutoriel Spring Boot qui montre comment créer une API REST simple pour gérer les joueurs des Lakers.
Ce tuto fait suite à une explication manuscrite que j'ai rédigé (elle sera disponible bientôt)

## Fonctionnalités

1. **Voir tous les joueurs**
   - `GET /api/players/lakers` - Retourne la liste complète des joueurs

2. **Trouver un joueur par son numéro**
   - `GET /api/players/number/{number}` - Retourne les détails d'un joueur spécifique
   - Exemple: `/api/players/number/23` retournera les infos de LeBron James

3. **Ajouter un nouveau joueur**
   - `POST /api/players` - Ajoute un nouveau joueur à l'équipe
   - Corps de la requête (JSON) :
     ```json
     {
         "name": "Nouveau Joueur",
         "number": 99,
         "position": "Guard"
     }
     ```

4. **Trouver les joueurs par position**
   - `GET /api/players/position/{position}` - Retourne tous les joueurs d'une position donnée
   - Exemple: `/api/players/position/Forward`

## Comment ça marche ?

### L'Architecture

1. **Controller (Le Serveur)**
   - Reçoit les requêtes HTTP
   - Appelle le Service approprié
   - Retourne les réponses au client

2. **Service (Le Chef)**
   - Contient la logique métier
   - Gère la liste des joueurs
   - Effectue les opérations demandées

3. **Modèle (Le Joueur)**
   - Représente un joueur avec :
     - Nom
     - Numéro
     - Position

### Technologies Utilisées

- **Spring Boot** : Le framework principal
- **Lombok** : Pour réduire le code boilerplate
- **Spring Web** : Pour créer des API REST

## Comment lancer l'application

1. Assurez-vous d'avoir Java 17+ installé
2. Exécutez la classe `KayzenMonTutoSpringBootApplication`
3. L'API sera disponible sur `http://localhost:8080`

## Exemples de Requêtes

### Obtenir tous les joueurs
```
GET http://localhost:8080/api/players/lakers
```

### Obtenir un joueur par son numéro
```
GET http://localhost:8080/api/players/number/23
```

### Ajouter un nouveau joueur
```
POST http://localhost:8080/api/players
Content-Type: application/json

{
    "name": "Nouveau Joueur",
    "number": 99,
    "position": "Guard"
}
```

### Obtenir les joueurs par position
```
GET http://localhost:8080/api/players/position/Forward
```

## Auteur

Kayzen (oui oui, c'est moi)

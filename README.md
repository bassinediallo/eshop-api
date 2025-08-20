# ESHOP-API

API REST pour une application e-commerce développée avec Spring Boot 3.5.4.

## Fonctionnalités

- Gestion des utilisateurs (CRUD)
- Gestion des produits (CRUD)
- Gestion des commandes (CRUD)
- Base de données H2 en mémoire avec console web
- Architecture RESTful

## Prérequis

- Java 17 ou supérieur
- Maven 3.6.3 ou supérieur

## Installation

1. Cloner le dépôt :
   ```bash
   git clone https://github.com/bassinediallo/devoir_eshop.git
   cd eshop-api
   ```

2. Construire le projet :
   ```bash
   mvn clean install
   ```

3. Démarrer l'application :
   ```bash
   mvn spring-boot:run
   ```

## Structure du projet

```
eshop-api/
├── src/
│   ├── main/
│   │   ├── java/com/eshop/eshop_api/
│   │   │   ├── controller/    # Contrôleurs REST
│   │   │   ├── model/         # Entités JPA
│   │   │   ├── repository/    # Interfaces de repository
│   │   │   └── EshopApiApplication.java  # Classe principale
│   │   └── resources/
│   │       └── application.properties    # Configuration
│   └── test/                  # Tests unitaires et d'intégration
└── pom.xml                    # Configuration Maven
```

## Base de données H2

La base de données H2 est configurée pour fonctionner en mémoire avec les paramètres suivants :
- URL : `jdbc:h2:mem:eshopdb`
- Utilisateur : `sa`
- Mot de passe : (vide)

### Accès à la console H2

1. Démarrer l'application
2. Ouvrir un navigateur à l'adresse : http://localhost:8080/h2-console
3. Remplir les champs :
   - JDBC URL: jdbc:h2:mem:eshopdb
   - User Name: sa
   - Password: (laisser vide)

## API Endpoints

### Utilisateurs
- `GET /api/users` - Liste tous les utilisateurs
- `GET /api/users/{id}` - Récupère un utilisateur par son ID
- `POST /api/users` - Crée un nouvel utilisateur
- `PUT /api/users/{id}` - Met à jour un utilisateur existant
- `DELETE /api/users/{id}` - Supprime un utilisateur

### Produits
- `GET /api/produits` - Liste tous les produits
- `GET /api/produits/{id}` - Récupère un produit par son ID
- `POST /api/produits` - Crée un nouveau produit
- `PUT /api/produits/{id}` - Met à jour un produit existant
- `DELETE /api/produits/{id}` - Supprime un produit

### Commandes
- `GET /api/commandes` - Liste toutes les commandes
- `GET /api/commandes/{id}` - Récupère une commande par son ID
- `POST /api/commandes` - Crée une nouvelle commande
- `PUT /api/commandes/{id}` - Met à jour une commande existante
- `DELETE /api/commandes/{id}` - Supprime une commande

## Modèles de données

### Utilisateur
```java
@Entity
@Table(name = "utilisateurs")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String email;
    // Getters et Setters
}
```

### Produit
```java
@Entity
public class Produit {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String description;
    private double prix;
    private int quantiteStock;
    // Getters et Setters
}
```

### Commande
```java
@Entity
@Table(name = "commandes")
public class Commande {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    
    @ManyToOne
    @JoinColumn(name = "produit_id")
    private Produit produit;
    
    private int quantite;
    private LocalDateTime date;
    private double montant;
    // Getters et Setters
}
```

## Journalisation (Logging)

La configuration de journalisation par défaut de Spring Boot est utilisée. Les logs sont affichés dans la console.

## Tests

Pour exécuter les tests :
```bash
mvn test
```

## Dépannage

### Problèmes courants

1. **Erreur de port déjà utilisé** :
   - Vérifiez qu'aucune autre application n'utilise le port 8080
   - Modifiez le port dans `application.properties` avec `server.port=8081`

2. **Problèmes de base de données H2** :
   - Assurez-vous que l'URL de la base de données est correcte
   - Vérifiez que la base de données n'est pas verrouillée

## Licence

Ce projet est sous licence MIT. Voir le fichier `LICENSE` pour plus de détails.

## Auteur

Bassine Diallo

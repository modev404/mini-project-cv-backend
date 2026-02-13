# Mini Project CV - Backend

**Mini Project CV - Backend** est une API REST développée avec **Spring Boot** et **Hibernate/JPA**, permettant de gérer les CV des utilisateurs.  
Ce backend communique avec le frontend Angular pour la création, la modification et la visualisation des CV.

Ce projet a été réalisé par **Mohammed Nasri** et **Anas Boutaibi**.

---
## Fonctionnalités
- Gestion des utilisateurs (CRUD et authentification)
- Création, modification et suppression de CV
- Gestion des sections du CV : formations, expériences, compétences, langues, hobbies
- API REST sécurisée pour le frontend
- Intégration avec une base de données **H2** ou **SQL Server**

---

## Technologies utilisées
- **Spring Boot 3+** – Framework backend Java
- **Spring Data JPA / Hibernate** – ORM pour la base de données
- **Spring Security** – Authentification et autorisation
- **Lombok** – Réduction du code boilerplate
- **Maven** – Gestion des dépendances
- **Java 25** – Langage principal

---

## Installation
1. Cloner le dépôt : git clone https://github.com/modev404/mini-project-cv-backend.git
2. Se déplacer dans le dossier du projet :cd mini-project-cv-backend
3. Construire le projet avec Maven : mvn clean install

## Lancer l’application
Pour démarrer l’application en mode développement :
mvn spring-boot:run
L’API sera disponible par défaut sur : http://localhost:8080/api

## Structure du projet

src/
├── main/
│   ├── java/com/cv/cvbackend/
│   │   ├── controller/       # Contrôleurs REST
│   │   ├── entity/           # Entités JPA (User, CV, Formation, etc.)
|   |   |── dto/ # Objets de transfert de données (DTO)
│   │   ├── repository/       # Repositories Spring Data JPA
│   │   ├── service/          # Services pour la logique métier
│   │   └── CvbackendApplication.java
│   └── resources/
│       ├── application.properties


Auteurs

Mohammed Nasri – Backend, architecture Spring Boot, API REST

Anas Boutaibi – Backend, conception des entités, sécurité et intégration DB

















```bash
git clone https://github.com/modev404/mini-project-cv-backend.git

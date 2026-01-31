# EduPlatLearn – Backend Java (JPA / Hibernate / Spring Boot)

## Contexte pédagogique

Ce dépôt Git correspond au **TP fil rouge EduPlatLearn** du module  
**Programmation Java Avancée** (Master / MIAGE / Écoles d’ingénieurs).

Le projet a pour objectif de mettre en pratique, de manière progressive et professionnelle, les notions suivantes :
- conception métier
- mapping objet–relationnel (ORM)
- implémentation JPA / Hibernate
- structuration d’un backend Java moderne

Le développement suit une démarche proche d’un **projet backend réel en entreprise**.

---

## Organisation du module

Le TP est structuré en plusieurs parties pédagogiques :

### Partie 1 – Conception métier
- Analyse du besoin fonctionnel
- Modélisation UML
- Identification des entités métier
- Définition des règles métier et invariants

### Partie 2 – Objet → Relationnel / ORM
- Traduction UML → schéma relationnel
- Définition des cardinalités
- Choix des stratégies de mapping JPA
- Contraintes d’intégrité en base

### Partie 3 – Implémentation JPA / Hibernate (en cours)
- Implémentation des entités métier en Java
- Mapping JPA conforme au modèle UML
- Gestion des relations et de l’héritage
- Vérification de la cohérence par le code

### Partie 5 – API REST et professionnalisation (à venir)
- Architecture REST
- Controllers, services et repositories
- DTO et validation
- Gestion des erreurs HTTP
- Pagination, tri
- Documentation OpenAPI / Swagger

> ⚠️ Spring Boot est utilisé comme **socle technique**,  
> mais n’est enseigné en tant que sujet qu’à partir de la Partie 5.

---

## Stack technique

- Java 17+
- Spring Boot
- Spring Data JPA
- Hibernate
- Maven
- Base de données :
    - H2 (démarrage pédagogique)
    - PostgreSQL ou MySQL (environnement cible)

---
## Structure du projet
src/main/java/com/eduplatlearn
├── domain
│   └── Entités métier JPA
├── repository
│   └── Accès aux données (Spring Data JPA)
├── service
│   └── Logique applicative (introduite progressivement)
├── web
│   └── API REST (Partie 5)
└── config
└── Configuration technique




Les entités JPA sont placées dans le package `domain`, car elles représentent avant tout des **concepts métier**, indépendamment de la persistance.

---

## Organisation Git et branches

Le dépôt est structuré de manière pédagogique afin de suivre la progression du cours :

- `main`  
  Version de référence stable

- `step-01-setup`  
  Initialisation du projet Spring Boot

- `step-02-entities`  
  Création des entités métier simples

- `step-03-relations`  
  Implémentation des relations JPA

- `step-04-inheritance`  
  Héritage JPA (Ressource, Video, Texte, Fichier)

- `step-05-repositories`  
  Repositories Spring Data JPA

Chaque branche correspond à une **étape pédagogique identifiable**.

---

## Objectif final

À la fin du TP, le projet devra :
- refléter fidèlement le modèle métier UML
- respecter les bonnes pratiques JPA / Hibernate
- être prêt à être exposé via une API REST professionnelle

---

## Auteur

Enseignant : Marc TSIVANYO  / marctsivanyo@gmail.com
Module : Programmation Java Avancée  
TP fil rouge : EduPlatLearn
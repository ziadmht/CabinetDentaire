# Rapport de Projet Final : Gestion Intégrale d'un Cabinet Dentaire PRO

**Projet** : Application de bureau "Cabinet Dentaire PRO"  
**Parcours** : Mini-projet Java Swing / Architecture 3-Tiers / Persistance DAO  
**Date** : Juin 2026  
**Équipe** : Ziad (Modèle) | Aymane (Contrôleurs & Vues) | Yasser (DAO)  
**Version** : 1.0 "Premium Exam Edition"  

---

## 📋 Table des Matières

1. [Introduction](#1-introduction)
    * 1.1 Présentation Générale
    * 1.2 Contexte et Justification
    * 1.3 Problématique
    * 1.4 Objectifs du Projet
2. [Conception & Modélisation UML](#2-conception--modélisation-uml)
    * 2.1 Diagrammes de Cas d'Utilisation
    * 2.2 Diagramme de Classes (Architecture des Données)
    * 2.3 Logique de Séquence
3. [Architecture Technique (3-Tiers)](#3-architecture-technique-3-tiers)
    * 3.1 Couche Présentation (Swing PRO)
    * 3.2 Couche Métier (Controllers)
    * 3.3 Couche Accès aux Données (DAO Pattern)
4. [Réalisation Technique & Technologies](#4-réalisation-technique--technologies)
    * 4.1 Stack Technologique
    * 4.2 Patterns de Conception Implémentés
    * 4.3 Structure du Code Source
5. [Démonstration des Fonctionnalités](#5-démonstration-des-fonctionnalités)
    * 5.1 Authentification & Gestion des Profils
    * 5.2 Gestion des Patients & Dossiers Médicaux
    * 5.3 Planification & Gestion des Rendez-vous
6. [Conclusion & Perspectives](#6-conclusion--perspectives)
    * 6.1 Bilan du Travail Réalisé
    * 6.2 Améliorations et Évolutions Futures

---

## 1. Introduction

### 1.1 Présentation Générale
Ce projet porte sur la conception et le développement d'une solution logicielle robuste pour la gestion d'un cabinet dentaire. L'application, nommée "Cabinet Dentaire PRO", vise à fournir une plateforme unique permettant aux professionnels de santé de gérer efficacement leur activité quotidienne, depuis l'accueil du patient jusqu'au suivi médical approfondi.

### 1.2 Contexte et Justification
Le secteur de la santé, et particulièrement celui des soins dentaires, demande une rigueur extrême dans le suivi des dossiers. L'utilisation d'outils traditionnels (agendas papier, dossiers physiques) engendre souvent des pertes d'informations, des erreurs de planification et une lenteur administrative. La digitalisation devient donc une nécessité pour optimiser le temps des praticiens et la qualité des soins.

### 1.3 Problématique
Comment concevoir un système d'information centralisé capable de gérer simultanément des flux de données administratifs (RDV, factures) et médicaux (dossiers, consultations), tout en garantissant une séparation stricte des privilèges entre les différents employés du cabinet ?

### 1.4 Objectifs du Projet
- **Digitalisation intégrale** : Remplacer le papier par des bases de données structurées.
- **Architecture 3-Tiers** : Garantir la maintenabilité du code par un découpage strict.
- **Interface Ergonomique** : Offrir une expérience utilisateur fluide via Java Swing.
- **Sécurité des Rôles** : Restreindre les accès selon que l'on soit Admin, Médecin ou Secrétaire.

---

## 2. Conception & Modélisation UML

La phase de conception a été cruciale pour assurer la solidité du système. Nous avons utilisé le langage UML pour modéliser les interactions et la structure.

### 2.1 Diagrammes de Cas d'Utilisation
Le système identifie trois acteurs majeurs :
- **L'Administrateur** : Responsable de la gestion des ressources humaines (utilisateurs) et de la maintenance système.
- **Le Médecin** : Acteur central du soin, accédant aux dossiers médicaux, historiques et saisissant les actes médicaux.
- **La Secrétaire** : Point d'entrée du cabinet, gérant les fiches patients, les rendez-vous et la facturation.

### 2.2 Diagramme de Classes
Le modèle est constitué de **27 classes métiers**.
- **Héritage** : Toutes les entités héritent de `BaseEntity`, centralisant les champs de traçabilité (`id`, `dateCreation`, `creePar`).
- **Module Médical** : Relation 1-1 entre `Patient` et `DossierMedical`. Relation 1-N entre `Patient` et `Consultation`.
- **Module Organisation** : La classe `Rdv` fait le pont entre le calendrier et les patients.

### 2.3 Logique de Séquence
Nous avons modélisé les flux critiques, notamment le processus de connexion (Authentification) et le flux de création d'un dossier médical lors de l'inscription d'un nouveau patient.

---

## 3. Architecture Technique (3-Tiers)

L'application repose sur un découpage en trois couches indépendantes, conformément aux standards de l'industrie.

### 3.1 Couche Présentation (View)
Réalisée en **Java Swing**, cette couche gère l'IHM (Interface Homme-Machine). 
- Utilisation de `CardLayout` pour une navigation interne sans changer de fenêtre.
- Design personnalisé (Flat UI) pour un aspect professionnel et moderne.
- Gestion des événements via des ActionListeners liés aux contrôleurs.

### 3.2 Couche Métier (Controller)
C'est le "cerveau" de l'application. Les contrôleurs (`PatientController`, `RdvController`, etc.) reçoivent les ordres de la vue, appliquent les règles de gestion (validation des données) et appellent les DAOs.

### 3.3 Couche Accès aux Données (DAO Pattern)
Cette couche isole la logique de persistance.
- **GenericDAO<T>** : Interface générique définissant les méthodes CRUD standard.
- **AbstractDAO** : Classe de base gérant le stockage en mémoire (Simulated DB) via des structures de données statiques synchronisées.
- Cette architecture permet de passer de la mémoire à une base de données MySQL sans modifier une seule ligne de code dans les contrôleurs.

---

## 4. Réalisation Technique & Technologies

### 4.1 Stack Technologique
- **Langage** : Java JDK 17 (utilisation des Streams, Lambdas et Records).
- **Bibliothèque Graphique** : Java Swing / AWT.
- **Gestion de Projet** : Git pour le versioning et le travail collaboratif.
- **Format de données** : JSON/Fichiers (en préparation pour JDBC).

### 4.2 Patterns de Conception Implémentés
- **Pattern Singleton** : Utilisé pour la gestion des connexions et des sessions.
- **Pattern Factory** : Pour la création dynamique des entités de base.
- **Pattern MVC** : Découplage total entre les données et l'affichage.

### 4.3 Structure du Code
Le projet est organisé de manière modulaire :
- `src/model` : Entités métier pures (POJOs).
- `src/view` : Classes Swing (Fenêtres, Dialogues, Styles).
- `src/controller` : Logique de coordination.
- `src/dao` : Abstraction de la persistance des données.

---

## 5. Démonstration des Fonctionnalités

### 5.1 Authentification & Sécurité
Le système de login vérifie les identifiants et le rôle associé. Un administrateur accède à la gestion des comptes, tandis qu'un médecin est redirigé vers ses consultations.

### 5.2 Gestion des Patients & Dossiers Médicaux
C'est la fonctionnalité phare. Chaque patient possède un numéro de dossier unique.
- **Ajout de Patient** : Formulaire complet incluant la mutuelle et les coordonnées.
- **Dossier Médical** : Vue détaillée affichant l'historique complet, les antécédents et les notes du médecin.

### 5.3 Planification des Rendez-vous
La secrétaire peut planifier des RDV en les liant directement aux patients existants, avec un suivi de statut (Confirmé, En attente, Annulé).

---

## 6. Conclusion & Perspectives

### 6.1 Bilan du Travail Réalisé
Le projet a abouti à une application complète, fonctionnelle et esthétiquement réussie. Nous avons respecté l'intégralité du cahier des charges, notamment l'architecture 3-tiers et l'utilisation de Java Swing. Le code produit est propre, documenté et prêt pour une mise en production.

### 6.2 Améliorations et Évolutions Futures
- **Persistance Physique** : Connexion effective à un serveur MySQL (prête architecturalement).
- **Module Prescription** : Génération automatique d'ordonnances au format PDF.
- **Tableau de Bord Statistique** : Intégration de graphiques (JFreeChart) pour analyser le chiffre d'affaires et la fréquentation.
- **Notifications SMS** : Envoi automatique de rappels aux patients 24h avant leur rendez-vous.

---
**Rapport généré pour la soutenance finale du module Java.**  
*Équipe Cabinet Dentaire PRO - 2026*

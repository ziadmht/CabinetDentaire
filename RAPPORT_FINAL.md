# Rapport de Projet Final : Gestion d'un Cabinet Dentaire PRO

**Application** : Système de Gestion Intégrale "Cabinet Dentaire PRO"  
**Technologies** : Java 17+ | Swing (Flat Design) | Architecture 3-Tiers (MVC/DAO)  
**Équipe** : Ziad (Modèle) | Aymane (Contrôleurs & Vues) | Yasser (DAO)  
**Version** : 1.0 "Exam-Ready" | **Date** : Juin 2026  

---

## 📋 Table des Matières
1. [Introduction](#1-introduction)
2. [Conception & Modélisation](#2-conception--modélisation)
3. [Architecture Technique (3-Tiers)](#3-architecture-technique-3-tiers)
4. [Réalisation & Technologies](#4-réalisation--technologies)
5. [Démonstration des Fonctionnalités](#5-démonstration-des-fonctionnalités)
6. [Conclusion & Perspectives](#6-conclusion--perspectives)

---

## 1. Introduction

### 1.1 Présentation
Ce projet consiste en le développement d'une application de bureau professionnelle pour la gestion complète d'un cabinet dentaire. L'objectif est de digitaliser l'ensemble du cycle de vie des patients, de la prise de rendez-vous à la gestion des dossiers médicaux confidentiels.

### 1.2 Objectifs Stratégiques
- **Centralisation** : Unifier les données patients, les plannings et les historiques médicaux.
- **Sécurité** : Garantir un accès restreint selon le rôle (Médecin, Secrétaire, Admin).
- **Efficacité** : Automatiser la génération des numéros de dossiers et le suivi des consultations.

---

## 2. Conception & Modélisation

### 2.1 Diagramme de Cas d'Utilisation
L'application distingue trois flux de travail principaux conformes aux spécifications :
- **Administrateur** : Contrôle total du système, gestion des comptes utilisateurs et des rôles.
- **Médecin** : Cœur du métier, accès aux dossiers médicaux complets et saisie des diagnostics.
- **Secrétaire** : Gestion administrative, accueil des patients, planification des RDV et facturation.

### 2.2 Modélisation des Classes
Le système repose sur **27 classes métiers** héritant d'une `BaseEntity` commune pour assurer la traçabilité (dates de création, auteurs des modifications). Les relations (1-1 pour le dossier médical, 1-N pour les consultations) respectent strictement les diagrammes UML fournis.

---

## 3. Architecture Technique (3-Tiers)

L'application suit scrupuleusement l'architecture **3-Tiers** demandée :

1.  **Couche Présentation (View)** : Interface graphique réalisée en **Java Swing** avec un design moderne (Flat UI). Utilisation de `CardLayout` pour une navigation fluide sans ouverture de fenêtres multiples.
2.  **Couche Métier (Controller)** : Contrôleurs spécialisés (`AuthController`, `PatientController`, `RdvController`) assurant la logique de validation et le lien entre l'UI et les données.
3.  **Couche d'Accès aux Données (DAO)** : Implémentation du pattern DAO avec `GenericDAO<T>`. Utilisation d'un moteur de persistance statique garantissant l'intégrité des données durant la session.

---

## 4. Réalisation & Technologies

### 4.1 Stack Technique
- **Langage** : Java JDK 17 (utilisation intensive des Streams et Optionals).
- **GUI** : Java Swing (AWT) avec gestion personnalisée des couleurs et polices (Segoe UI).
- **Architecture** : MVC (Modèle-Vue-Contrôleur) + DAO.
- **Données** : Persistance en mémoire via `AbstractDAO` avec structure prête pour migration JDBC/MySQL.

### 4.2 Organisation du Code
- `src/model` : Entités POJO pures.
- `src/view` : Composants graphiques et dialogues.
- `src/controller` : Logique applicative.
- `src/dao` : Abstraction de la persistance.

---

## 5. Démonstration des Fonctionnalités

*(Note : Insérer les captures d'écran correspondantes ici)*

### 5.1 Authentification & Sécurité
**Capture 1 : Fenêtre de Login**
*Légende : Interface d'entrée sécurisée. Le système identifie le rôle de l'utilisateur et adapte le menu latéral en conséquence.*

### 5.2 Gestion des Patients (Module Médical)
**Capture 2 : Tableau des Patients**
*Légende : Liste exhaustive des patients pré-chargés avec leurs informations (Téléphone, Mutuelle, N° Dossier unique).*

### 5.3 Le Dossier Médical (Point Fort)
**Capture 3 : Vue Détail Dossier**
*Légende : Accès instantané à l'historique médical d'un patient. Indispensable pour le diagnostic du médecin.*

### 5.4 Planification des Rendez-vous
**Capture 4 : Formulaire RDV**
*Légende : Dialogue de planification permettant de lier un patient à une plage horaire et un motif spécifique.*

---

## 6. Conclusion & Perspectives

### 6.1 Résumé
Le projet "Cabinet Dentaire PRO" livre une solution complète, stable et esthétiquement aboutie. La séparation claire entre les couches techniques assure une maintenance aisée pour les futurs développeurs.

### 6.2 Perspectives
- **Migration SQL** : Activation de la couche JDBC pour un stockage permanent sur serveur MySQL.
- **Notifications** : Module d'envoi automatique de rappels par Email pour les rendez-vous.
- **Module Finances** : Extension des fonctionnalités de calcul des revenus et charges avec graphiques statistiques.

---
**Équipe de développement** | Juin 2026

# Rapport de Projet : Gestion d'un Cabinet Dentaire

## 1. Introduction
### Présentation générale du projet
Ce projet consiste en le développement d'une application de bureau pour la gestion intégrale d'un cabinet dentaire. L'objectif est de digitaliser les processus administratifs et médicaux pour améliorer l'efficacité du cabinet et la qualité du suivi des patients.

### Contexte
Dans un cabinet dentaire traditionnel, la gestion des dossiers patients, des rendez-vous et de la facturation se fait souvent manuellement ou via des outils non synchronisés. Ce projet répond au besoin de centralisation des données.

### Problématique
Comment optimiser la gestion quotidienne d'un cabinet dentaire (RDV, dossiers médicaux, facturation) tout en assurant la sécurité des données et la séparation des rôles (Admin, Médecin, Secrétaire) ?

### Objectifs
- Digitalisation des dossiers médicaux (antécédents, consultations, prescriptions).
- Gestion automatisée du calendrier et des rendez-vous.
- Suivi financier (factures, revenus, charges).
- Interface intuitive adaptée aux différents profils d'utilisateurs.

---

## 2. Conception
La conception repose sur une approche orientée objet avec une modélisation UML complète.

### 2.1. Diagramme de cas d’utilisation
L'application distingue trois acteurs principaux :
- **Administrateur :** Gestion des utilisateurs, des rôles, des sauvegardes et des logs système.
- **Médecin :** Gestion des dossiers médicaux, consultations, certificats, ordonnances et suivi de sa propre caisse.
- **Secrétaire :** Accueil des patients, planification des rendez-vous, facturation et gestion du tableau de bord.

*(Note : Insérer ici les captures des pages 1, 2 et 3 du document "Conception du projet de module.pdf")*

### 2.2. Diagramme de classes
Le système est structuré autour d'une entité de base `BaseEntity` assurant la traçabilité (id, date de création, etc.). Les entités sont organisées en modules :
- **Module Utilisateur :** Admin, Médecin, Secrétaire, Rôles.
- **Module Médical :** Patient, DossierMédical, Consultation, Ordonnance, Prescription, Médicament.
- **Module Organisation :** RDV, AgendaMensuel, Acte, InterventionMédecin.
- **Module Financier :** Facture, SituationFinancière, Revenus, Charges.

*(Note : Insérer ici les captures des pages 4, 5 et 6 du document "Conception du projet de module.pdf")*

---

## 3. Réalisation
### Technologies utilisées
- **Langage :** Java (JDK 17+)
- **Interface Graphique :** Swing / Console (Interface modulaire).
- **Architecture :** 3-Tiers (Présentation, Service/Controller, DAO).
- **Gestion des données :** SGBD (MySQL) avec JDBC.

### Architecture 3-Tiers & Organisation du Code
L'application respecte strictement la séparation des préoccupations avec une organisation en packages :

1. **Couche Présentation (`src/view`) :** 
   - `MenuPrincipal` : Point d'entrée gérant l'aiguillage selon les rôles.
   - `AdminView`, `MedecinView`, `SecretaireView` : Interfaces spécifiques à chaque acteur.
2. **Couche Contrôleur (`src/controller`) :** 
   - `AuthController` : Gère l'authentification et la logique de session.
   - `PatientController`, `RdvController`, `FactureController` : Coordonnent les actions entre les vues et les données.
3. **Couche DAO (`src/dao`) :** 
   - `GenericDAO<T>` : Interface générique définissant les opérations CRUD standards.
   - `AbstractDAO` : Implémentation de base pour la réutilisation du code.
   - Implémentations spécifiques : `PatientDAO`, `ConsultationDAO`, `RdvDAO`, etc.
4. **Modèle (`src/model`) :** 
   - Plus de 25 classes représentant les entités métier (POJO).

---

## 4. Démonstration
*(Note : Dans cette section, vous devez ajouter des captures d'écran de votre application en exécution avec les légendes suivantes)*

- **Capture 1 : Menu Principal et Authentification**
  *Légende : Interface de bienvenue et système de login sécurisé par email/mot de passe.*
- **Capture 2 : Espace Administrateur**
  *Légende : Gestion des comptes utilisateurs, attribution des rôles et privilèges.*
- **Capture 3 : Espace Médecin - Consultation**
  *Légende : Saisie des observations médicales et création d'ordonnances pour un patient.*
- **Capture 4 : Espace Secrétaire - Planning**
  *Légende : Gestion de l'agenda mensuel et planification des nouveaux rendez-vous.*

---

## 5. Conclusion et perspectives
### Résumé
Le projet a permis de livrer une application complète respectant l'architecture 3-tiers demandée. La séparation claire entre les couches permet une maintenance aisée et une robustesse face aux évolutions futures.

### Perspectives
- **Migration Swing Totale :** Finaliser l'ensemble des formulaires en interface graphique Swing pour une expérience utilisateur enrichie.
- **Module de Statistiques Avancées :** Intégration de graphiques pour l'analyse de performance financière du cabinet.
- **Rappels automatiques :** Système de notifications par email pour les rendez-vous à venir.

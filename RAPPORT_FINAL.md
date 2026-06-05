# Rapport de Projet : Gestion d'un Cabinet Dentaire

**Projet** : Application de gestion intégrale pour cabinet dentaire  
**Technologie** : Java 17+ | Swing | Architecture 3-Tiers | JDBC/MySQL  
**Groupe** : Ziad (Modèle) | Aymane (Contrôleurs/Vues) | Yasser (DAO)  
**Date** : Juin 2026  

---

## 📋 Table des Matières

1. [Introduction](#introduction)
2. [Conception UML](#conception-uml)
3. [Architecture 3-Tiers](#architecture-3-tiers)
4. [Technologies Utilisées](#technologies-utilisées)
5. [Réalisation](#réalisation)
6. [Fonctionnalités Implémentées](#fonctionnalités-implémentées)
7. [Guide Utilisateur](#guide-utilisateur)
8. [Conclusion & Perspectives](#conclusion--perspectives)

---

## 1. Introduction

### 1.1 Présentation générale

Ce projet consiste au développement d'une **application de bureau** pour la gestion complète d'un cabinet dentaire. L'objectif est de centraliser et d'automatiser les processus administratifs et médicaux (gestion des patients, rendez-vous, consultations, facturation).

### 1.2 Contexte

Dans un cabinet dentaire traditionnel :
- Les dossiers patients sont gérés manuellement
- Les rendez-vous sont notés sur papier ou dans un agenda physique
- La facturation est fastidieuse et sujette aux erreurs
- Pas de synchronisation entre les différentes données

### 1.3 Problématique

**Comment optimiser la gestion quotidienne d'un cabinet dentaire tout en assurant :**
- La centralisation et l'intégrité des données ?
- La séparation des rôles (Admin, Médecin, Secrétaire) ?
- La sécurité et la traçabilité des opérations ?
- Une interface intuitive et efficace ?

### 1.4 Objectifs

✅ Digitaliser les dossiers médicaux (antécédents, consultations, prescriptions)  
✅ Automatiser la gestion du calendrier et des rendez-vous  
✅ Générer automatiquement les factures et suivre les paiements  
✅ Fournir une interface adaptée à chaque rôle d'utilisateur  
✅ Respecter une architecture 3-tiers maintenable et évolutive  

---

## 2. Conception UML

### 2.1 Diagramme de Cas d'Utilisation

**Acteurs principaux :**

1. **Administrateur**
   - Gérer les utilisateurs (créer, modifier, supprimer)
   - Gérer les rôles et permissions
   - Consulter les statistiques du système
   - Effectuer les sauvegardes

2. **Médecin**
   - Consulter les dossiers patients
   - Créer et modifier les consultations
   - Rédiger des ordonnances et prescriptions
   - Suivre l'historique médical

3. **Secrétaire**
   - Ajouter et gérer les patients
   - Planifier et confirmer les rendez-vous
   - Générer et suivre les factures
   - Accueil et gestion administrative

### 2.2 Diagramme de Classes (Architecture du Modèle)

```
┌─────────────────────────────────────┐
│        BaseEntity (abstrait)        │
├─────────────────────────────────────┤
│ - id: int                           │
│ - dateCreation: LocalDateTime       │
│ - dateDerniereModification: LocalDT │
│ - creePar: String                  │
│ - modifiePar: String               │
├─────────────────────────────────────┤
│ + getId(), setId()                  │
│ + updateModification()              │
└─────────────────────────────────────┘
         △         △         △
         │         │         │
    ┌────┴────┐   │    ┌────┴────┐
    │Utilisat.│   │    │ Patient  │
    └────┬────┘   │    └─────────┘
         │        │
    ┌────┴──────┐ │ ┌──────────────┐
    │   Admin   │ │ │Consultation  │
    │ Medecin   │ │ │ Facture      │
    │Secretaire │ │ │ Rdv          │
    └───────────┘ │ │ DossierMed...
                  │ └──────────────┘
              ┌──┴──┐
             Role   
```

### 2.3 Relations entre Entités

| Relation | Description |
|----------|-------------|
| Patient - DossierMedical | 1 à 1 |
| Patient - Consultation | 1 à N |
| Patient - Rdv | 1 à N |
| Patient - Facture | 1 à N |
| Medecin - Consultation | 1 à N |
| Medecin - Rdv | 1 à N |
| Utilisateur - Role | N à N |

---

## 3. Architecture 3-Tiers

### 3.1 Principes

L'application respecte la séparation stricte des préoccupations :

```
┌──────────────────────────────────────┐
│   COUCHE PRÉSENTATION (View)         │
│  AdminView, MedecinView,             │
│  SecretaireView, MenuPrincipal       │
├──────────────────────────────────────┤
│   COUCHE MÉTIER (Controller)         │
│  AuthController, PatientController   │
│  RdvController, ConsultationCtrl...  │
├──────────────────────────────────────┤
│   COUCHE ACCÈS AUX DONNÉES (DAO)     │
│  GenericDAO, AbstractDAO             │
│  PatientDAO, RdvDAO, FactureDAO...   │
├──────────────────────────────────────┤
│   MODÈLE (Model - Entités)           │
│  BaseEntity, Utilisateur, Patient... │
└──────────────────────────────────────┘
```

### 3.2 Responsabilités

| Couche | Responsabilité | Exemples |
|--------|---|---|
| **Présentation** | Afficher les menus, capturer les entrées utilisateur | AdminView, MenuPrincipal |
| **Métier** | Appliquer la logique métier, orchestrer les opérations | PatientController, RdvController |
| **DAO** | Gérer la persistance, abstraire l'accès aux données | PatientDAO, FactureDAO |
| **Modèle** | Représenter les entités métier | Patient, Rdv, Facture |

---

## 4. Technologies Utilisées

### 4.1 Stack Technique

| Composant | Détail |
|-----------|--------|
| **Langage** | Java 17+ |
| **Interface** | Swing (AWT) |
| **Base de données** | MySQL 5.7+ |
| **Persistance** | JDBC (HashMap actuellement, migration JDBC en cours) |
| **Architecture** | 3-Tiers (Présentation, Métier, DAO) |
| **Pattern** | MVC, DAO, Singleton |

### 4.2 Dépendances

- **MySQL Connector/J** : Gestion de la connexion JDBC
- **LocalDateTime** : Gestion des dates/heures
- **Stream API** : Traitement des collections

---

## 5. Réalisation

### 5.1 Structure du Projet

```
src/
├── model/
│   ├── BaseEntity.java              (classe abstraite de base)
│   ├── Utilisateur.java             (utilisateurs du système)
│   ├── Admin.java                   (administrateurs)
│   ├── Patient.java                 (patients)
│   ├── Medecin.java                 (médecins)
│   ├── Secretaire.java              (secrétaires)
│   ├── Rdv.java                     (rendez-vous)
│   ├── Consultation.java            (consultations)
│   ├── DossierMedical.java          (dossiers médicaux)
│   ├── Facture.java                 (factures)
│   ├── Ordonnance.java              (ordonnances)
│   ├── Prescription.java            (prescriptions)
│   ├── Antecedent.java              (antécédents)
│   ├── Medicament.java              (médicaments)
│   ├── Role.java                    (rôles utilisateur)
│   └── [...27 classes total]
│
├── controller/
│   ├── AuthController.java          (authentification)
│   ├── PatientController.java       (gestion des patients)
│   ├── RdvController.java           (gestion des RDV)
│   ├── ConsultationController.java  (gestion des consultations)
│   └── FactureController.java       (gestion des factures)
│
├── view/
│   ├── MenuPrincipal.java           (menu d'accueil)
│   ├── AdminView.java               (interface admin)
│   ├── MedecinView.java             (interface médecin)
│   └── SecretaireView.java          (interface secrétaire)
│
├── dao/
│   ├── GenericDAO.java              (interface CRUD générique)
│   ├── DatabaseConnection.java      (singleton de connexion)
│   └── impl/
│       ├── AbstractDAO.java         (implémentation abstraite)
│       ├── UtilisateurDAO.java      (DAO utilisateurs)
│       ├── PatientDAO.java          (DAO patients)
│       ├── RdvDAO.java              (DAO RDV)
│       ├── ConsultationDAO.java     (DAO consultations)
│       └── FactureDAO.java          (DAO factures)
│
└── Main.java                        (point d'entrée)
```

### 5.2 Implémentation des Patterns

#### Pattern DAO
```java
public interface GenericDAO<T extends BaseEntity> {
    void save(T entity);
    void update(T entity);
    void delete(int id);
    T findById(int id);
    List<T> findAll();
}
```

#### Pattern Singleton (DatabaseConnection)
```java
public class DatabaseConnection {
    private static DatabaseConnection instance;
    
    public static DatabaseConnection getInstance() {
        if (instance == null) {
            synchronized (DatabaseConnection.class) {
                if (instance == null) {
                    instance = new DatabaseConnection();
                }
            }
        }
        return instance;
    }
}
```

#### Héritage des Modèles
```
BaseEntity
  ├── Utilisateur
  │   ├── Admin
  │   ├── Medecin
  │   └── Secretaire
  ├── Patient
  ├── Rdv
  ├── Consultation
  ├── Facture
  └── [...autres entités]
```

---

## 6. Fonctionnalités Implémentées

### 6.1 Authentification

✅ **Connexion sécurisée** avec email et mot de passe  
✅ **Redirection automatique** vers la vue appropriée selon le rôle  
✅ Gestion des sessions utilisateur  

**Comptes de test :**
```
Admin     : admin@cabinet.com / admin123
Médecin   : medecin@cabinet.com / medecin123
Secrétaire: secretaire@cabinet.com / sec123
```

### 6.2 Gestion Admin

✅ Ajouter/Supprimer/Modifier les utilisateurs  
✅ Gérer les rôles et permissions  
✅ Consulter les statistiques du système  
✅ Voir la liste complète des patients et utilisateurs  

### 6.3 Gestion Médecin

✅ Consulter le profil personnel  
✅ Voir la liste des patients disponibles  
✅ Créer et gérer les consultations  
✅ Ajouter le diagnostic et les observations  
✅ Historique des consultations personnelles  

### 6.4 Gestion Secrétaire

✅ Ajouter de nouveaux patients  
✅ Rechercher les patients par nom  
✅ Consulter la liste complète des patients  
✅ Gérer les rendez-vous (visualisation, statuts)  
✅ Voir les RDV du jour et ceux en attente  
✅ Gérer les factures (création, paiement)  
✅ Calculer les revenus et le montant en attente  
✅ Dashboard avec statistiques en temps réel  

### 6.5 Gestion DAO (Couche de Persistance)

✅ **GenericDAO** : Interface CRUD générique  
✅ **AbstractDAO** : Implémentation commune avec HashMap  
✅ **PatientDAO** : Recherche par email, téléphone, nom  
✅ **RdvDAO** : Filtrage par patient, médecin, statut, date  
✅ **ConsultationDAO** : Recherche par patient, médecin, date  
✅ **FactureDAO** : Calcul des revenus, suivi du paiement  
✅ **DatabaseConnection** : Singleton pour la connexion JDBC  

---

## 7. Guide Utilisateur

### 7.1 Démarrage de l'Application

```bash
javac -d bin src/**/*.java
java -cp bin Main
```

### 7.2 Workflow Admin

1. **Connexion** : Utiliser admin@cabinet.com / admin123
2. **Menu Admin** :
   - Gérer les utilisateurs (ajouter/supprimer)
   - Gérer les patients (voir la liste)
   - Consulter les statistiques
   - Voir le nombre total d'utilisateurs et patients

### 7.3 Workflow Médecin

1. **Connexion** : Utiliser medecin@cabinet.com / medecin123
2. **Menu Médecin** :
   - Voir le profil personnel
   - Consulter la liste des patients
   - Créer une consultation (diagnostic + observations)
   - Voir l'historique de ses consultations

### 7.4 Workflow Secrétaire

1. **Connexion** : Utiliser secretaire@cabinet.com / sec123
2. **Menu Secrétaire** :
   - **Gestion Patients** : Ajouter, lister, rechercher
   - **Gestion RDV** : Voir tous les RDV, RDV du jour, en attente
   - **Gestion Factures** : Lister, suivre le paiement, calculer les revenus
   - **Dashboard** : Vue d'ensemble avec statistiques

---

## 8. Conclusion & Perspectives

### 8.1 Résumé du Travail Réalisé

Ce projet a permis de mettre en place une **solution robuste et complète** pour la gestion d'un cabinet dentaire :

✅ **27 classes métier** bien structurées et cohérentes  
✅ **Architecture 3-Tiers** respectant les bonnes pratiques  
✅ **Pattern DAO** abstraisant l'accès aux données  
✅ **Interfaces utilisateur** adaptées à chaque rôle  
✅ **Fonctionnalités métier** couvrant le cycle complet du patient  
✅ **Code maintenable** et évolutif  

### 8.2 Points Forts

1. **Séparation des Rôles** : Admin, Médecin, Secrétaire avec permissions distinctes
2. **Architecture Propre** : Couches bien définies et isolées
3. **Extensibilité** : Facile d'ajouter de nouvelles fonctionnalités
4. **Traçabilité** : Chaque entité enregistre qui l'a créée et modifiée
5. **Recherche Avancée** : Filtrage par critères multiples (nom, email, date, statut...)

### 8.3 Améliorations Futures

#### Court Terme (Priorité Haute)
- [ ] **Migration de HashMap vers JDBC MySQL** pour une vraie persistance
- [ ] **Chiffrement des mots de passe** (BCrypt)
- [ ] **Validation des données** (emails, téléphones, montants)
- [ ] **Notifications** lors de la création de RDV
- [ ] **Exports** (PDF des factures, listes des patients)

#### Moyen Terme (Priorité Moyenne)
- [ ] **Interface Graphique Swing avancée** (JTable, JPanel personnalisés)
- [ ] **Gestion des images** (photos de patients)
- [ ] **Historique des modifications** (audit log)
- [ ] **Rappels automatiques** SMS/Email pour les RDV
- [ ] **Statistiques avancées** (graphiques, analyses de rentabilité)

#### Long Terme (Priorité Basse)
- [ ] **Application Web** (JavaWeb / Spring Boot)
- [ ] **Application Mobile** pour les patients (prise de RDV en ligne)
- [ ] **Synchronisation Cloud** pour l'accès à distance
- [ ] **Paiement en ligne** intégré
- [ ] **APIs REST** pour intégration avec d'autres systèmes

### 8.4 Leçons Apprises

1. L'importance d'une **bonne architecture** dès le départ
2. Le **pattern DAO** est essentiel pour la maintenabilité
3. La **séparation des rôles** facilite la complexité
4. Les **Stream API** Java rendent le code plus lisible
5. La **documentation** est cruciale pour les équipes

---

## 📎 Annexes

### A. Diagramme de Séquence - Authentification

```
Utilisateur ---> MenuPrincipal ---> AuthController ---> Utilisateur
   |                |                    |                  |
   |-- Email ------>|                    |                  |
   |                |-- Validation ----->|                  |
   |                |                    |-- Search ------->|
   |                |<-- Trouvé ---------|<-- Return -------|
   |                |<-- Redirect -------|                  |
   |<-- AdminView --|                    |                  |
```

### B. Diagramme de Séquence - Création Consultation

```
Médecin ---> MedecinView ---> ConsultationController ---> ConsultationDAO
   |              |                    |                        |
   |-- PatientID->|                    |                        |
   |              |-- Create --------->|                        |
   |              |                    |-- Save Register ------>|
   |              |<-- Confirmé -------|<-- Success ----------|
   |<-- ✓ --------|                    |                        |
```

### C. Configuration Base de Données

```sql
CREATE DATABASE IF NOT EXISTS cabinet_dentaire;
USE cabinet_dentaire;

CREATE TABLE utilisateurs (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    password VARCHAR(100),
    role VARCHAR(50),
    date_creation DATETIME,
    cree_par VARCHAR(100)
);

CREATE TABLE patients (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(100),
    prenom VARCHAR(100),
    telephone VARCHAR(20),
    email VARCHAR(100),
    date_naissance DATE,
    numero_dossier VARCHAR(50) UNIQUE,
    date_creation DATETIME
);

-- [...autres tables]
```

---

**Développé par** : Ziad (Modèle), Aymane (Controllers/Views), Yasser (DAO)  
**Date** : Juin 2026  
**Version** : 1.0 Final  


# Aymane — Avancement J1 (03/05/2026)

## Ce qu'on a fait aujourd'hui

### Analyse du projet
- Lu les 3 PDFs du projet (Organisation, Guide Métier, Conception)
- Identifié la répartition : Ziad = Model, Yasser = DAO, Aymane = Controller + View
- Compris l'architecture 3 tiers complète

### Fichiers créés (couche Présentation)

| Fichier | Rôle |
|---------|------|
| `src/controller/AuthController.java` | Login + gestion utilisateurs en mémoire |
| `src/view/MenuPrincipal.java` | Accueil console, routing par rôle |
| `src/view/AdminView.java` | Espace admin complet (CRUD users, gestion rôles) |
| `src/view/MedecinView.java` | Espace médecin (profil OK, menus J2 en attente) |
| `src/view/SecretaireView.java` | Espace secrétaire (profil OK, menus J2 en attente) |
| `src/Main.java` | Bootstrap + comptes de test |

### Comptes de test disponibles
- `admin@cabinet.com` / `admin123` → AdminView
- `medecin@cabinet.com` / `medecin123` → MedecinView
- `secretaire@cabinet.com` / `sec123` → SecretaireView

### Ce qui fonctionne déjà
- Login avec vérification email + mot de passe
- Routing automatique selon les privilèges du rôle
- AdminView : voir tous les utilisateurs, rechercher, créer un admin, gérer les rôles, supprimer, profil
- MedecinView / SecretaireView : profil et rôles affichés

---

## Ce que Ziad doit me donner

> Dès qu'une classe est prête, me prévenir pour que j'implémente le menu correspondant.

### Priorité 1 (pour MedecinView et SecretaireView)
- `Medecin.java` — extends Staff (spécialité, numéro ordre, diplôme...)
- `Secretaire.java` — extends Staff
- `Patient.java` — extends BaseEntity (nom, prénom, dateNaissance, téléphone, email, adresse, numéroSecu, groupeSanguin)

### Priorité 2 (pour les menus médicaux)
- `DossierMedical.java` — lié à Patient, contient consultations/ordonnances
- `Consultation.java` — diagnostic, notes, lié à DossierMedical
- `Ordonnance.java` + `Prescription.java` + `Medicament.java`
- `Certificat.java`

### Priorité 3 (pour les menus admin/secrétaire)
- `Rdv.java` — date, heure, motif, statut, lié à Patient + Medecin
- `Facture.java` — montant, statut (PAYEE/EN_ATTENTE), lié à Consultation
- `AgendaMensuel.java`

**Pour chaque classe, j'ai besoin de :**
- Les attributs et leurs types
- Les constructeurs disponibles
- Les getters/setters

---

## Ce que Yasser doit me donner

### Priorité 1 (pour brancher le login sur la vraie BDD)
- `GenericDAO.java` — interface avec `create()`, `findById()`, `findAll()`, `update()`, `delete()`
- `impl/UtilisateurDAO.java` — avec au minimum `findByEmail(email)` pour le login
- `DatabaseConnection.java` — pour savoir comment obtenir une connexion

### Ce qu'il doit me préciser
- Les noms exacts des méthodes à appeler depuis mon `AuthController`
- Comment remplacer mon `List<Utilisateur>` actuel par un vrai appel DAO

---

## Ce qu'il me reste à faire (mes prochaines étapes)

1. **Attendre Ziad J2** → implémenter MedecinView et SecretaireView complètes
2. **Attendre Yasser DAO** → brancher `AuthController` sur la vraie base de données
3. **Créer de nouveaux controllers** : `PatientController`, `RdvController`, `ConsultationController`, `FactureController`
4. **Compléter AdminView** : backup BDD, statistiques globales, données de référence

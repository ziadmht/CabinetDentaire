# Cabinet Dentaire - Suivi d'avancement

## 📅 04/05/2026 - État d'avancement J1 & J2

### ✅ Ziad (Model) - Terminé
La couche **Model** est quasi-complète avec 26+ classes implémentées.
- **Base :** `BaseEntity`, `Role`, `Utilisateur`, `Staff`, `Admin`
- **Médical :** `Medecin`, `Secretaire`, `Patient`, `DossierMedical`, `Consultation`, `Ordonnance`, `Prescription`, `Medicament`, `Antecedent`
- **Organisation :** `Rdv`, `AgendaMensuel`, `Notification`, `Acte`, `InterventionMedecin`
- **Gestion :** `Facture`, `SituationFinanciere`, `Revenues`, `Charges`, `Statistiques`, `CabinetMedical`

**Push GitHub :** ✅ Effectué dans `src/model/`

---

### ✅ Aymane (Controller + View) - Avancement J1
Fichiers créés (en attente d'intégration des modèles de Ziad) :
- `AuthController.java` (Login + gestion utilisateurs en mémoire)
- `MenuPrincipal.java` (Accueil console, routing par rôle)
- `AdminView.java` (Espace admin complet : CRUD users, gestion rôles)
- `MedecinView.java` (Structure de base, profil OK)
- `SecretaireView.java` (Structure de base, profil OK)
- `Main.java` (Bootstrap + comptes de test)

**Comptes de test disponibles :**
- `admin@cabinet.com` / `admin123` → AdminView
- `medecin@cabinet.com` / `medecin123` → MedecinView
- `secretaire@cabinet.com` / `sec123` → SecretaireView

**Fonctionnel :**
- Login avec vérification email/mot de passe.
- Routing automatique selon les privilèges.
- AdminView : lister les utilisateurs, recherche, création, gestion des rôles, suppression.

---

### ⏳ Yasser (DAO) - Priorités immédiates
Pour brancher le système sur la base de données, Aymane a besoin de :
1. **GenericDAO.java** : Interface avec `create()`, `findById()`, `findAll()`, `update()`, `delete()`.
2. **UtilisateurDAO.java** : Avec la méthode `findByEmail(email)` pour le login.
3. **DatabaseConnection.java** : Singleton pour gérer la connexion JDBC.

---

## 📋 Tâches restantes & Priorités

| Tâche | Responsable | Priorité | État |
|-------|-------------|----------|------|
| Structure DAO (Generic + Connection) | Yasser | 🔴 Haute | À faire |
| UtilisateurDAO (implémentation) | Yasser | 🔴 Haute | À faire |
| Intégration des modèles J2 dans les Views | Aymane | 🟡 Moyenne | En cours |
| Controllers métier (Patient, Rdv, Facture) | Aymane | 🟡 Moyenne | À faire |
| Statistiques et Backup BDD | Aymane | 🟢 Basse | À faire |

---

## 🔗 Liens Utiles
- **Repo GitHub :** [Lien du repo]
- **Documentation :** Dossier `docs/` (PDFs Analyse & Conception)

---

## 📢 Prochaine synchro
**Objectif :** Brancher le `AuthController` sur la vraie base de données dès que Yasser livre les premiers DAO.

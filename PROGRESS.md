# Cabinet Dentaire - Suivi d'avancement

## 📅 14/05/2026 - Branche `integration` — État J1+J2 complet

### ✅ Ziad (Model) - TERMINÉ (27 classes)
- **Base :** `BaseEntity`, `Role`, `Utilisateur`, `Staff`, `Admin`
- **Médical :** `Medecin`, `Secretaire`, `Patient`, `DossierMedical`, `Consultation`, `Ordonnance`, `Prescription`, `Medicament`, `Antecedent`
- **Organisation :** `Rdv`, `AgendaMensuel`, `Notification`, `Acte`, `InterventionMedecin`
- **Gestion :** `Facture`, `SituationFinanciere`, `Revenues`, `Charges`, `Statistiques`, `CabinetMedical`

**Push GitHub :** ✅ `src/model/` — branche `main`

---

### ✅ Aymane (Controller + View) - J1 INTÉGRÉ
Intégré dans la branche `integration` sur base du modèle complet de Ziad :
- `src/controller/AuthController.java` — Login + gestion utilisateurs en mémoire
- `src/view/MenuPrincipal.java` — Accueil console, routing par rôle
- `src/view/AdminView.java` — Espace admin complet (CRUD users, gestion rôles)
- `src/view/MedecinView.java` — Profil OK, menus J2 en attente DAO
- `src/view/SecretaireView.java` — Profil OK, menus J2 en attente DAO
- `src/Main.java` — Bootstrap + comptes de test

**Comptes de test :**
- `admin@cabinet.com` / `admin123` → AdminView
- `medecin@cabinet.com` / `medecin123` → MedecinView
- `secretaire@cabinet.com` / `sec123` → SecretaireView

**Prochaines étapes Aymane :**
- Implémenter MedecinView et SecretaireView complètes (modèles Ziad disponibles)
- Brancher AuthController sur UtilisateurDAO (voir `aymaneprogress1.md`)
- Créer PatientController, RdvController, ConsultationController, FactureController

---

### ✅ Yasser (DAO) - Structure de base LIVRÉE
Architecture DAO dans `src/dao/` — respecte le principe d'héritage (Ziad) :

```
dao/
  GenericDAO.java          ← interface CRUD générique <T extends BaseEntity>
  DatabaseConnection.java  ← singleton JDBC MySQL (localhost:3306/cabinet_dentaire)
  impl/
    AbstractDAO.java       ← abstract class, implémentation HashMap en mémoire
    UtilisateurDAO.java    ← extends AbstractDAO + findByEmail() pour le login
```

**Pour brancher AuthController sur UtilisateurDAO** (voir `aymaneprogress1.md`)

**Prochaines étapes Yasser :**
- PatientDAO, MedecinDAO, SecretaireDAO (quand Aymane en a besoin)
- RdvDAO, DossierMedicalDAO, ConsultationDAO, FactureDAO
- Passer AbstractDAO de HashMap → JDBC quand la BDD MySQL est prête

---

## 📋 Tâches restantes

| Tâche | Responsable | Priorité | État |
|-------|-------------|----------|------|
| Brancher AuthController sur UtilisateurDAO | Aymane | 🔴 Haute | À faire |
| PatientDAO, MedecinDAO, SecretaireDAO | Yasser | 🔴 Haute | À faire |
| MedecinView complète (DossierMedical, Consultation) | Aymane | 🟡 Moyenne | À faire |
| SecretaireView complète (Patient, Rdv, Facture) | Aymane | 🟡 Moyenne | À faire |
| RdvDAO, ConsultationDAO, FactureDAO | Yasser | 🟡 Moyenne | À faire |
| Controllers métier (PatientController, RdvController...) | Aymane | 🟡 Moyenne | À faire |
| Passer DAO de HashMap vers JDBC MySQL | Yasser | 🟢 Basse | À faire |
| Statistiques et Backup BDD | Aymane | 🟢 Basse | À faire |

---

## 🔗 Liens Utiles
- **Repo GitHub :** https://github.com/ziadmht/CabinetDentaire
- **Branche intégration :** `integration`
- **Documentation :** Dossier `docs/` (PDFs Analyse & Conception)

---

## 📢 Prochaine synchro
**Objectif :** Aymane branche AuthController sur UtilisateurDAO + Yasser livre PatientDAO/MedecinDAO.

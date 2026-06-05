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

> ✅ Modèle complet — 27 classes disponibles dans `src/model/` (intégration branch)

### Prochaines étapes Aymane
1. Implémenter MedecinView complète (Medecin, Patient, DossierMedical, Consultation)
2. Implémenter SecretaireView complète (Patient, Rdv, Facture)
3. Brancher AuthController sur UtilisateurDAO (Yasser)
4. Créer PatientController, RdvController, ConsultationController, FactureController

---

## Ce que Yasser doit me donner

### ✅ Livré dans `integration` branch
- `GenericDAO.java` — interface CRUD générique
- `dao/impl/AbstractDAO.java` — implémentation mémoire (HashMap)
- `dao/impl/UtilisateurDAO.java` — avec `findByEmail(email)` pour le login
- `dao/DatabaseConnection.java` — singleton JDBC MySQL

### Comment brancher AuthController sur UtilisateurDAO
Remplacer `List<Utilisateur> utilisateurs` dans AuthController par :
```java
private final UtilisateurDAO utilisateurDAO;

public Utilisateur login(String email, String password) {
    return utilisateurDAO.findByEmail(email)
        .filter(u -> password.equals(u.getPassword()))
        .orElse(null);
}
```

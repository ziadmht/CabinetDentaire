# Cabinet Dentaire - Guide de Démarrage

## 🚀 Installation et Exécution

### Prérequis
- **JDK 17+** installé
- **MySQL 5.7+** (optionnel, pour la persistance)
- **IDE** : IntelliJ IDEA, Eclipse, ou VSCode

### Étapes de Démarrage

#### 1. Compiler le Projet
```bash
# Windows
compile.bat

# Linux/Mac
./compile.sh
```

#### 2. Exécuter l'Application
```bash
java -cp bin Main
```

#### 3. Se Connecter

**Compte de Test Final (SUPER ADMIN)**
```
Email : test@cabinet.com
MDP   : test123
```

**Compte Admin**
```
Email : admin@cabinet.com
MDP   : admin123
```

**Compte Médecin**
```
Email : medecin@cabinet.com
MDP   : medecin123
```

**Compte Secrétaire**
```
Email : secretaire@cabinet.com
MDP   : sec123
```

---

## 📊 Architecture du Projet

```
CabinetDentaire/
├── src/
│   ├── model/          (27 classes entités)
│   ├── controller/     (5 contrôleurs métier)
│   ├── view/           (4 interfaces utilisateur)
│   ├── dao/            (6 DAOs + interfaces)
│   └── Main.java       (point d'entrée)
├── bin/                (fichiers compilés)
├── docs/               (documentation)
└── README.md           (ce fichier)
```

---

## ✨ Fonctionnalités Principales

### Admin
- ✅ Gestion des utilisateurs (CRUD)
- ✅ Gestion des rôles
- ✅ Statistiques du système

### Médecin
- ✅ Consultation des patients
- ✅ Création de consultations
- ✅ Historique médical

### Secrétaire
- ✅ Gestion des patients
- ✅ Planification des RDV
- ✅ Gestion des factures
- ✅ Dashboard avec statistiques

---

## 🗂️ Structure des DAOs

### Pattern DAO Implémenté

```java
public interface GenericDAO<T extends BaseEntity> {
    void save(T entity);
    void update(T entity);
    void delete(int id);
    T findById(int id);
    List<T> findAll();
}
```

### DAOs Disponibles

| DAO | Fonctionnalités |
|-----|------------------|
| **PatientDAO** | find by email, téléphone, nom |
| **RdvDAO** | find by patient, médecin, date, statut |
| **ConsultationDAO** | find by patient, médecin, date |
| **FactureDAO** | calcul revenus, suivi paiement |
| **UtilisateurDAO** | find by email (login) |

---

## 💾 Persistance des Données

### Actuellement
- **HashMap** pour le stockage en mémoire
- Les données sont perdues à l'arrêt de l'application

### Migration Prévue
- **MySQL** via JDBC
- Classe `DatabaseConnection` (Singleton) prête
- Scripts SQL dans `/docs/database.sql`

---

## 🔒 Sécurité

### Implémenté
- ✅ Validation des emails et mots de passe
- ✅ Gestion des rôles et permissions
- ✅ Traçabilité (creePar, modifiePar)

### À Faire
- ❌ Chiffrement des mots de passe (BCrypt)
- ❌ JWT/Sessions
- ❌ Audit logs détaillés

---

## 📝 Exemples d'Utilisation

### Ajouter un Patient
```java
PatientController pc = new PatientController();
pc.createPatient(
    "Dupont", 
    "Jean", 
    LocalDate.of(1990, 5, 15),
    "0612345678",
    "jean.dupont@email.com"
);
```

### Créer une Consultation
```java
ConsultationController cc = new ConsultationController();
Consultation c = new Consultation();
c.setPatientId(1);
c.setMedecinId(2);
c.setDiagnostic("Carie détectée");
cc.createConsultation(c);
```

### Calculer les Revenus
```java
FactureController fc = new FactureController();
double total = fc.getTotalRevenue();
System.out.println("Total: " + total + " DH");
```

---

## 🐛 Débogage

### Afficher tous les patients
```java
patientController.getAllPatients()
    .forEach(p -> System.out.println(p));
```

### Afficher les RDV du jour
```java
rdvController.getRdvOfToday()
    .forEach(r -> System.out.println(r.getDateRdv()));
```

---

## 📞 Support

Pour toute question ou problème :
- Vérifier les logs de la console
- Consulter le `RAPPORT_FINAL.md`
- Vérifier la structure du projet

---

**Version** : 1.0 Final  
**Dernière mise à jour** : Juin 2026

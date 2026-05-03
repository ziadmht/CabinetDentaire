package view;

import controller.AuthController;
import model.Admin;
import model.Role;
import model.Utilisateur;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class AdminView {

    private final Utilisateur admin;
    private final AuthController authController;
    private final Scanner scanner;
    private boolean connected;

    public AdminView(Utilisateur admin, AuthController authController, Scanner scanner) {
        this.admin = admin;
        this.authController = authController;
        this.scanner = scanner;
        this.connected = true;
    }

    public void afficherMenu() {
        while (connected) {
            System.out.println("\n┌──────────────────────────────────────────┐");
            System.out.println("│             ESPACE ADMIN                 │");
            System.out.printf( "│   Connecte : %-28s│%n", admin.getNom());
            System.out.println("├──────────────────────────────────────────┤");
            System.out.println("│   1. Voir tous les utilisateurs          │");
            System.out.println("│   2. Rechercher un utilisateur           │");
            System.out.println("│   3. Creer un nouvel Admin               │");
            System.out.println("│   4. Gerer les roles d'un utilisateur    │");
            System.out.println("│   5. Supprimer un utilisateur            │");
            System.out.println("│   6. Mon profil                          │");
            System.out.println("│   0. Deconnexion                         │");
            System.out.println("└──────────────────────────────────────────┘");
            System.out.print("Votre choix : ");

            String choix = scanner.nextLine().trim();
            switch (choix) {
                case "1" -> voirTousLesUtilisateurs();
                case "2" -> rechercherUtilisateur();
                case "3" -> creerNouvelAdmin();
                case "4" -> gererRoles();
                case "5" -> supprimerUtilisateur();
                case "6" -> monProfil();
                case "0" -> seDeconnecter();
                default  -> System.out.println("  Choix invalide.");
            }
        }
    }

    // ─── Option 1 ──────────────────────────────────────────────────────────────

    private void voirTousLesUtilisateurs() {
        List<Utilisateur> liste = authController.getTousLesUtilisateurs();
        System.out.println("\n=== LISTE DES UTILISATEURS (" + liste.size() + ") ===");
        if (liste.isEmpty()) {
            System.out.println("  Aucun utilisateur enregistre.");
            pauserEcran();
            return;
        }
        System.out.printf("%-5s %-22s %-32s %-15s%n", "ID", "Nom", "Email", "Roles");
        System.out.println("-".repeat(78));
        for (Utilisateur u : liste) {
            String roles = u.getRoles().isEmpty() ? "(aucun)" :
                    u.getRoles().stream().map(Role::getLibelle).toList().toString();
            System.out.printf("%-5d %-22s %-32s %-15s%n",
                    u.getId(), u.getNom(), u.getEmail(), roles);
        }
        System.out.println("-".repeat(78));
        pauserEcran();
    }

    // ─── Option 2 ──────────────────────────────────────────────────────────────

    private void rechercherUtilisateur() {
        System.out.print("\nEntrez l'ID de l'utilisateur : ");
        String input = scanner.nextLine().trim();
        try {
            int id = Integer.parseInt(input);
            Optional<Utilisateur> opt = authController.chercherParId(id);
            if (opt.isPresent()) {
                Utilisateur u = opt.get();
                System.out.println("\n--- DETAIL UTILISATEUR ---");
                System.out.println("  ID         : " + u.getId());
                System.out.println("  Nom        : " + u.getNom());
                System.out.println("  Email      : " + u.getEmail());
                System.out.println("  Roles      : " + u.getRoles().stream().map(Role::getLibelle).toList());
                System.out.println("  Cree le    : " + u.getDateCreation());
                System.out.println("  Cree par   : " + u.getCreePar());
                System.out.println("  Modifie par: " + u.getModifiePar());
            } else {
                System.out.println("  Aucun utilisateur avec l'ID " + id + ".");
            }
        } catch (NumberFormatException e) {
            System.out.println("  ID invalide. Entrez un nombre entier.");
        }
        pauserEcran();
    }

    // ─── Option 3 ──────────────────────────────────────────────────────────────

    private void creerNouvelAdmin() {
        System.out.println("\n--- CREER UN NOUVEL ADMIN ---");
        System.out.print("Nom                : ");
        String nom = scanner.nextLine().trim();
        System.out.print("Email              : ");
        String email = scanner.nextLine().trim();
        System.out.print("Mot de passe       : ");
        String password = scanner.nextLine().trim();
        System.out.print("Niveau (SUPER_ADMIN / ADMIN_STANDARD) : ");
        String niveauAcces = scanner.nextLine().trim().toUpperCase();
        System.out.print("Departement (IT / GESTION / RH)       : ");
        String departement = scanner.nextLine().trim().toUpperCase();

        if (nom.isEmpty() || email.isEmpty() || password.isEmpty()) {
            System.out.println("  Nom, email et mot de passe sont obligatoires.");
            pauserEcran();
            return;
        }

        int newId = authController.genererNouvelId();
        Admin nouvelAdmin = new Admin(nom, email, password, niveauAcces, departement);
        nouvelAdmin.setId(newId);
        nouvelAdmin.setCreePar(admin.getNom());

        List<String> privileges = niveauAcces.equals("SUPER_ADMIN")
                ? List.of("ALL_PRIVILEGES", "CREATE_USER", "DELETE_USER", "BACKUP", "RESTORE")
                : List.of("CREATE_USER", "VIEW_STATS");
        Role role = new Role(niveauAcces.equals("SUPER_ADMIN") ? "SUPER_ADMIN" : "ADMIN", privileges);
        role.setId(newId * 100);
        nouvelAdmin.addRole(role);

        authController.ajouterUtilisateur(nouvelAdmin);
        System.out.println("  Admin cree avec succes. ID attribue : " + newId);
        pauserEcran();
    }

    // ─── Option 4 ──────────────────────────────────────────────────────────────

    private void gererRoles() {
        System.out.print("\nEntrez l'ID de l'utilisateur a modifier : ");
        String input = scanner.nextLine().trim();
        try {
            int id = Integer.parseInt(input);
            Optional<Utilisateur> opt = authController.chercherParId(id);
            if (opt.isEmpty()) {
                System.out.println("  Utilisateur introuvable.");
                return;
            }
            Utilisateur u = opt.get();
            boolean gestion = true;
            while (gestion) {
                System.out.println("\n--- GESTION DES ROLES : " + u.getNom() + " ---");
                System.out.println("  Roles actuels : " + u.getRoles().stream().map(Role::getLibelle).toList());
                System.out.println("  1. Ajouter un role");
                System.out.println("  2. Retirer un role");
                System.out.println("  0. Retour");
                System.out.print("Choix : ");
                String choix = scanner.nextLine().trim();
                switch (choix) {
                    case "1" -> ajouterRole(u);
                    case "2" -> retirerRole(u);
                    case "0" -> gestion = false;
                    default  -> System.out.println("  Choix invalide.");
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("  ID invalide.");
        }
    }

    private void ajouterRole(Utilisateur u) {
        System.out.println("  Roles disponibles : SUPER_ADMIN, ADMIN, MEDECIN, SECRETAIRE");
        System.out.print("Libelle du role a ajouter : ");
        String libelle = scanner.nextLine().trim().toUpperCase();

        List<String> privileges = switch (libelle) {
            case "SUPER_ADMIN" -> List.of("ALL_PRIVILEGES", "CREATE_USER", "DELETE_USER", "BACKUP", "RESTORE");
            case "ADMIN"       -> List.of("CREATE_USER", "VIEW_STATS");
            case "MEDECIN"     -> List.of("VIEW_PATIENT", "CREATE_CONSULTATION", "CREATE_ORDONNANCE");
            case "SECRETAIRE"  -> List.of("CREATE_PATIENT", "CREATE_RDV", "CREATE_FACTURE");
            default            -> List.of();
        };

        if (privileges.isEmpty()) {
            System.out.println("  Role non reconnu.");
            return;
        }
        Role role = new Role(libelle, privileges);
        u.addRole(role);
        u.updateModification(admin.getNom());
        System.out.println("  Role '" + libelle + "' ajoute a " + u.getNom() + ".");
    }

    private void retirerRole(Utilisateur u) {
        if (u.getRoles().isEmpty()) {
            System.out.println("  Cet utilisateur n'a aucun role.");
            return;
        }
        System.out.print("Libelle du role a retirer : ");
        String libelle = scanner.nextLine().trim().toUpperCase();
        boolean removed = u.getRoles().removeIf(r -> r.getLibelle().equals(libelle));
        if (removed) {
            u.updateModification(admin.getNom());
            System.out.println("  Role '" + libelle + "' retire.");
        } else {
            System.out.println("  Ce role n'existe pas pour cet utilisateur.");
        }
    }

    // ─── Option 5 ──────────────────────────────────────────────────────────────

    private void supprimerUtilisateur() {
        System.out.print("\nEntrez l'ID de l'utilisateur a supprimer : ");
        String input = scanner.nextLine().trim();
        try {
            int id = Integer.parseInt(input);
            if (id == admin.getId()) {
                System.out.println("  Vous ne pouvez pas supprimer votre propre compte.");
                pauserEcran();
                return;
            }
            Optional<Utilisateur> opt = authController.chercherParId(id);
            if (opt.isEmpty()) {
                System.out.println("  Utilisateur introuvable.");
                pauserEcran();
                return;
            }
            System.out.print("  Confirmer la suppression de '" + opt.get().getNom() + "' ? (oui/non) : ");
            String confirm = scanner.nextLine().trim().toLowerCase();
            if (confirm.equals("oui")) {
                authController.supprimerUtilisateur(id);
                System.out.println("  Utilisateur supprime avec succes.");
            } else {
                System.out.println("  Suppression annulee.");
            }
        } catch (NumberFormatException e) {
            System.out.println("  ID invalide.");
        }
        pauserEcran();
    }

    // ─── Option 6 ──────────────────────────────────────────────────────────────

    private void monProfil() {
        System.out.println("\n=== MON PROFIL ===");
        System.out.println("  Nom        : " + admin.getNom());
        System.out.println("  Email      : " + admin.getEmail());
        System.out.println("  Roles      : " + admin.getRoles().stream().map(Role::getLibelle).toList());
        System.out.println("  Cree le    : " + admin.getDateCreation());
        System.out.println("  Cree par   : " + admin.getCreePar());
        if (admin instanceof Admin a) {
            System.out.println("  Niveau     : " + a.getNiveauAcces());
            System.out.println("  Departement: " + a.getDepartement());
        }
        pauserEcran();
    }

    // ─── Deconnexion ───────────────────────────────────────────────────────────

    private void seDeconnecter() {
        System.out.println("  Deconnexion de " + admin.getNom() + ". A bientot !");
        connected = false;
    }

    // ─── Utilitaire ────────────────────────────────────────────────────────────

    private void pauserEcran() {
        System.out.print("\n  [Appuyez sur Entree pour continuer...]");
        scanner.nextLine();
    }
}
